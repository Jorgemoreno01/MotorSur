package pro.motorsur.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import pro.motorsur.database.ConexionBD;
import pro.motorsur.modelo.Propietario;

public class PropietarioDAO {


    public Propietario obtenerPropietario(String rut) {
         String sqlObtenerPropietario = "SELECT rut, nombre_completo, numero_telefono FROM propietario WHERE rut = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
        PreparedStatement ps = conn.prepareStatement(sqlObtenerPropietario)){

            ps.setString(1,rut);
            ResultSet rs = ps.executeQuery();

            if (rs.next()){
                String rutEncontrado = rs.getString("rut");
                String nombreCompleto = rs.getString("nombre_completo");
                String numeroTelefono = rs.getString("numero_telefono");

                return new Propietario(rutEncontrado,nombreCompleto,numeroTelefono);

            }
            return null;
        }catch (SQLException e){
            throw new RuntimeException("Error al buscar propietario por RUT.", e);
        }
    }

    public void registrarPropietario(Propietario propietario) {
        String sqlInsertarPropietario = "INSERT INTO propietario(rut,nombre_completo,numero_telefono) VALUES(?,?,?)";

        try(Connection conn = ConexionBD.obtenerConexion();
        PreparedStatement ps = conn.prepareStatement(sqlInsertarPropietario)){

            ps.setString(1,propietario.getRut());
            ps.setString(2,propietario.getNombreCompleto());
            ps.setString(3,propietario.getNumeroTelefono());

            int resultado = ps.executeUpdate();

            if (resultado == 0) {
                throw new RuntimeException("Error al insertar propietario");
            }
        }catch (SQLException e){
            throw new RuntimeException("Error al registrar propietario.", e);
        }
    }

}
