package pro.motorsur.modelo;

import pro.motorsur.dao.PropietarioDAO;
import pro.motorsur.dao.VehiculoDAO;
import pro.motorsur.database.ConexionBD;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class PruebaMotoSur {
    public static void main(String[] args) {
        VehiculoDAO vehiculoDAO = new VehiculoDAO();

        List<Vehiculo> vehiculos = vehiculoDAO.obtenerVehiculos();

        for (Vehiculo vehiculo : vehiculos) {

            System.out.println("Patente: " + vehiculo.getPatente());
            System.out.println("Marca: " + vehiculo.getMarca());
            System.out.println("Modelo: " + vehiculo.getModelo());
            System.out.println("Estado: " + vehiculo.getEstadoMantencion());
            System.out.println("Propietario: " + vehiculo.getPropietario().getNombreCompleto());

            System.out.println("---------------------------");
        }

        System.out.println("Total de vehículos recuperados: " + vehiculos.size());
    }
        /*Propietario propietario = new Propietario(
                "33333333-4",
                "Carlos Ramirez",
                "912345678"
        );
        Auto auto = new Auto(
                "Toyota",
                "Corolla",
                2020,
                45000,
                "ABCD12",
                4,
                Combustible.GASOLINA
        );
        VehiculoDAO vehiculoDAO = new VehiculoDAO();
        //vehiculoDAO.registrarAuto(auto);

        System.out.println("Vehículo registrado correctamente.");

        PropietarioDAO pdao = new PropietarioDAO();
        Propietario propietario = pdao.obtenerPropietario("11111111-1");
        System.out.println(propietario.getRut());
        System.out.println(propietario.getNombreCompleto());
        System.out.println(propietario.getNumeroTelefono());

        Propietario nuevoPropietario = new Propietario(
                "22222222-2",
                "Maria Gonzalez",
                "987654321"
        );
        pdao.registrarPropietario(nuevoPropietario);
        propietario = pdao.obtenerPropietario("22222222-2");
        System.out.println(propietario.getRut());
        System.out.println(propietario.getNombreCompleto());
        System.out.println(propietario.getNumeroTelefono());

        ConexionBD conexionBD;
        try (Connection conexion = ConexionBD.obtenerConexion()) {

            System.out.println("Conexión exitosa con Oracle.");
            System.out.println("Base de datos: " + conexion.getMetaData().getDatabaseProductName());
            System.out.println("Usuario conectado: " + conexion.getMetaData().getUserName());

        } catch (SQLException e) {

            System.out.println("Error al conectar con Oracle.");
            e.printStackTrace();

        }

        Propietario nPropietario = new Propietario("12345678-9","Juan Pérez", "912345678");
        System.out.println(nPropietario.getNombreCompleto());
        System.out.println(nPropietario.getNumeroTelefono());
        Auto auto1 = new Auto("Toyota", "Corolla", 2020,50000,"AB1234", 4, Combustible.GASOLINA);
        Motocicleta moto1 = new Motocicleta("Yamaha", "FZ", 2022,15000,"ABC12", 300, TipoUso.URBANO);
        Camion camion1 = new Camion("Volvo", "FH", 2019, 120000,"BCDF12",20,4);
        //Auto auto2 = new Auto("Toyota", "Corolla", 2020,50000,"AB1235", 4, Combustible.GASOLINA);

        nPropietario.agregarVehiculo(auto1);
        nPropietario.agregarVehiculo(moto1);
        nPropietario.agregarVehiculo(camion1);


        System.out.println(nPropietario.getVehiculos().size());
        System.out.println(auto1.getPropietario().getNombreCompleto());

        Taller nTaller = new Taller();
        nTaller.registrarVehiculo(auto1);
        nTaller.registrarVehiculo(moto1);
        nTaller.registrarVehiculo(camion1);
        System.out.println(nTaller.getVehiculos().size());
        try {
        nTaller.registrarVehiculo(auto1);} catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println(nTaller.getVehiculos().size());

        System.out.println(auto1.getEstadoMantencion());
        auto1.avanzarEstado();
        System.out.println(auto1.getEstadoMantencion());
        auto1.avanzarEstado();
        System.out.println(auto1.getEstadoMantencion());
        auto1.avanzarEstado();
        System.out.println(auto1.getEstadoMantencion());
        nTaller.entregarVehiculo(auto1);
        System.out.println(nTaller.getVehiculos().size());
        System.out.println(auto1.getPropietario().getNombreCompleto());
        auto1.iniciarNuevoMantenimiento();
        System.out.println(auto1.getEstadoMantencion());*/

    }

