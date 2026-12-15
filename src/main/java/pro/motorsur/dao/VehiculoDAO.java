package pro.motorsur.dao;

import pro.motorsur.database.ConexionBD;
import pro.motorsur.modelo.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VehiculoDAO {

    public void registrarVehiculo(Vehiculo vehiculo, Propietario propietario) {
        String sqlInsertarVehiculo = "INSERT INTO vehiculo(patente,marca,modelo,anio_fabricacion,kilometraje,estado_mantencion,propietario_rut) VALUES(?,?,?,?,?,?,?)";

        try (Connection conn = ConexionBD.obtenerConexion()){
            conn.setAutoCommit(false);
            try(PreparedStatement ps = conn.prepareStatement(sqlInsertarVehiculo)) {

                ps.setString(1, vehiculo.getPatente());
                ps.setString(2, vehiculo.getMarca());
                ps.setString(3, vehiculo.getModelo());
                ps.setInt(4, vehiculo.getAnioFabricacion());
                ps.setInt(5, vehiculo.getKilometraje());
                ps.setString(6, vehiculo.getEstadoMantencion().name());
                ps.setString(7, propietario.getRut());


                int resultado = ps.executeUpdate();
                if (resultado != 1) {
                    throw new RuntimeException("No se pudo registrar un vehiculo");
                }

                if (vehiculo instanceof Auto auto){
                    String sqlInsertarAuto = "INSERT INTO auto(vehiculo_patente,cantidad_puertas,combustible) VALUES(?,?,?)";

                    try (PreparedStatement psAuto = conn.prepareStatement(sqlInsertarAuto)) {
                        psAuto.setString(1, auto.getPatente());
                        psAuto.setInt(2, auto.getCantidadPuertas());
                        psAuto.setString(3, auto.getCombustible().name());

                        int resultadoAuto = psAuto.executeUpdate();
                        if (resultadoAuto != 1) {
                            throw new RuntimeException("No se pudo registrar un auto");
                        }

                    }

                } else if (vehiculo instanceof Motocicleta motocicleta){
                    String sqlInsertarMotocicleta = "INSERT INTO motocicleta(vehiculo_patente, cilindrada, tipo_uso) VALUES(?,?,?)";

                    try(PreparedStatement psMoto = conn.prepareStatement(sqlInsertarMotocicleta)) {
                        psMoto.setString(1, motocicleta.getPatente());
                        psMoto.setInt(2, motocicleta.getCilindrada());
                        psMoto.setString(3, motocicleta.getTipoUso().name());

                        int resultadoMoto = psMoto.executeUpdate();
                        if (resultadoMoto != 1) {
                            throw new RuntimeException("No se pudo registrar un motocicleta");
                        }
                    }

                } else if (vehiculo instanceof Camion camion){
                    String sqlIngresarCamion = "INSERT INTO camion(vehiculo_patente, capacidad_carga, cantidad_ejes) VALUES(?,?,?)";

                    try(PreparedStatement psCamion = conn.prepareStatement(sqlIngresarCamion)) {
                        psCamion.setString(1, camion.getPatente());
                        psCamion.setDouble(2, camion.getCapacidadCarga());
                        psCamion.setInt(3, camion.getCantidadEjes());

                        int resultadoCamion = psCamion.executeUpdate();
                        if (resultadoCamion != 1) {
                            throw new RuntimeException("No se pudo registrar un camion");
                        }
                    }

                } else {
                    throw new IllegalArgumentException("El tipo de vehiculo no esta reconocido");
                }

                conn.commit();


            } catch (SQLException | RuntimeException ex) {
                try {
                    conn.rollback();
                } catch (SQLException errorRollback) {
                    ex.addSuppressed(errorRollback);
                }
                throw ex;
            }

        }catch(SQLException  e){
            throw new RuntimeException("Error al registrar el vehículo.", e);
        }
    }

    public void actualizarEstado(Vehiculo vehiculo, EstadoMantencion estadoMantencion) {
        String sqlActualizarEstado = "UPDATE VEHICULO SET ESTADO_MANTENCION = ? WHERE PATENTE = ?";

        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo");
        }

        if (estadoMantencion == null) {
            throw new IllegalArgumentException("El estado no puede ser nulo");
        }

        try (Connection conn = ConexionBD.obtenerConexion();
        PreparedStatement ps = conn.prepareStatement(sqlActualizarEstado)){

            ps.setString(1, estadoMantencion.name());
            ps.setString(2, vehiculo.getPatente());

            int resultado = ps.executeUpdate();
            if (resultado != 1) {
                throw new RuntimeException("No se pudo actualizar el estado del vehículo");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar estado", e);
        }
    }

    public List<Vehiculo> obtenerVehiculos() {
        List<Vehiculo> vehiculos = new ArrayList<>();
        Map<String, Propietario> propietarios = new HashMap<>();

        String sqlConsultaVehiculos =  """
    SELECT
        v.patente,
        v.marca,
        v.modelo,
        v.anio_fabricacion,
        v.kilometraje,
        v.estado_mantencion,
        p.rut,
        p.nombre_completo,
        p.numero_telefono,
        a.cantidad_puertas,
        a.combustible,
        m.cilindrada,
        m.tipo_uso,
        c.capacidad_carga,
        c.cantidad_ejes
    FROM vehiculo v
    INNER JOIN propietario p
        ON v.propietario_rut = p.rut
    LEFT JOIN auto a
        ON v.patente = a.vehiculo_patente
    LEFT JOIN motocicleta m
        ON v.patente = m.vehiculo_patente
    LEFT JOIN camion c
        ON v.patente = c.vehiculo_patente
    """;

        try(Connection conn = ConexionBD.obtenerConexion();
        PreparedStatement ps = conn.prepareStatement(sqlConsultaVehiculos);
        ResultSet rs = ps.executeQuery()){
            while (rs.next()) {
                String patente = rs.getString("patente");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");

                int anioFabricacion = rs.getInt("anio_fabricacion");
                int kilometraje = rs.getInt("kilometraje");

                EstadoMantencion estado = EstadoMantencion.valueOf(rs.getString("estado_mantencion"));

                String rut = rs.getString("rut");
                String nombreCompleto = rs.getString("nombre_completo");
                String numeroTelefono = rs.getString("numero_telefono");

                Propietario propietario = propietarios.get(rut);

                if (propietario == null) {
                    propietario = new Propietario(rut, nombreCompleto, numeroTelefono);
                    propietarios.put(rut, propietario);
                }


                Vehiculo vehiculo;
                if (rs.getObject("cantidad_puertas") != null) {
                    int cantidadPuertas = rs.getInt("cantidad_puertas");

                    Combustible combustible = Combustible.valueOf(rs.getString("combustible"));

                    Auto auto = new Auto(marca, modelo, anioFabricacion, kilometraje, patente, cantidadPuertas, combustible);

                    auto.restaurarEstado(estado);
                    vehiculo = auto;

                } else if (rs.getObject("cilindrada") != null) {
                    int cilindrada = rs.getInt("cilindrada");

                    TipoUso tipoUso = TipoUso.valueOf(rs.getString("tipo_uso"));

                    Motocicleta motocicleta = new Motocicleta(marca, modelo, anioFabricacion, kilometraje, patente, cilindrada, tipoUso);

                    motocicleta.restaurarEstado(estado);
                    vehiculo = motocicleta;

                } else if (rs.getObject("capacidad_carga") != null) {

                    double capacidadCarga = rs.getDouble("capacidad_carga");

                    int cantidadEjes = rs.getInt("cantidad_ejes");

                    Camion camion = new Camion(marca, modelo, anioFabricacion, kilometraje, patente,  capacidadCarga, cantidadEjes);

                    camion.restaurarEstado(estado);
                    vehiculo =  camion;
                } else {
                    throw new IllegalStateException("El vehículo no tiene un tipo reconocido en la base de datos: " + patente);
                }
                propietario.agregarVehiculo(vehiculo);
                vehiculos.add(vehiculo);
            }


        }catch(SQLException e){
            throw new RuntimeException("Error al obtener los vehículos desde la base de datos.", e);
        }

        return vehiculos;
    }
}
