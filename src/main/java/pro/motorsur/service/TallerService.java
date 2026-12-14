package pro.motorsur.service;

import pro.motorsur.dao.VehiculoDAO;
import pro.motorsur.modelo.EstadoMantencion;
import pro.motorsur.modelo.Propietario;
import pro.motorsur.modelo.Taller;
import pro.motorsur.modelo.Vehiculo;
import pro.motorsur.dao.PropietarioDAO;

import java.util.List;

public class TallerService {

    private final Taller taller;
    private final PropietarioDAO propietarioDAO;
    private final VehiculoDAO vehiculoDAO;

    public TallerService(Taller taller, PropietarioDAO propietarioDAO, VehiculoDAO vehiculoDAO) {
        if (taller == null) {
            throw new IllegalArgumentException("El taller no puede ser nulo");
        }
        if (propietarioDAO == null) {
            throw new IllegalArgumentException("El DAO del propietario no puede ser nulo");
        }
        if (vehiculoDAO == null) {
            throw new IllegalArgumentException("El DAO de vehiculo no puede ser nulo");
        }
        this.vehiculoDAO = vehiculoDAO;
        this.propietarioDAO = propietarioDAO;
        this.taller = taller;
    }

    public void entregarVehiculo(Vehiculo vehiculo) {
        taller.validarEntregaVehiculo(vehiculo);

        vehiculoDAO.actualizarEstado(vehiculo, EstadoMantencion.ENTREGADO);

        taller.entregarVehiculo(vehiculo);
    }

    public void avanzarEstado(Vehiculo vehiculo) {
        EstadoMantencion nuevoEstado = vehiculo.obtenerSiguienteEstado();

        vehiculoDAO.actualizarEstado(vehiculo, nuevoEstado);

        vehiculo.avanzarEstado();

    }

    public void reingresarVehiculo(Vehiculo vehiculo) {
        taller.validarReingresoVehiculo(vehiculo);

        vehiculoDAO.actualizarEstado(vehiculo, EstadoMantencion.RECIBIDO);

        taller.reingresarVehiculo(vehiculo);
    }

    public Propietario buscarPropietario(String rut){
        Propietario propietario = taller.buscarPropietario(rut);

        if (propietario == null) {
            propietario = propietarioDAO.obtenerPropietario(rut);

            if (propietario != null) {
                taller.registrarPropietario(propietario);
            }
        }

        return propietario;
    }

    public void registrarPropietario(Propietario propietario){
        if (propietario == null) {
            throw new IllegalArgumentException("El propietario no puede ser nulo");
        }

        if (buscarPropietario(propietario.getRut()) != null) {
            throw new IllegalArgumentException("El propietario ya está registrado");
        }

        propietarioDAO.registrarPropietario(propietario);
        taller.registrarPropietario(propietario);
    }

    public List<Vehiculo> obtenerVehiculos(){
        return taller.getVehiculos();
    }

    public List<Vehiculo> obtenerVehiculosEntregados(){
        return taller.obtenerVehiculosEntregados();
    }

    public void registrarVehiculo(Propietario propietario, Vehiculo vehiculo){
        if (propietario == null){
            throw new IllegalArgumentException("El propietario no puede ser nulo.");
        }
        Propietario propietarioRegistrado = buscarPropietario(propietario.getRut());

        if (propietarioRegistrado == null) {
            throw new IllegalArgumentException("El propietario no está registrado");
        }

        taller.validarRegistroVehiculo(vehiculo);
        propietarioRegistrado.validarVehiculo(vehiculo);

        vehiculoDAO.registrarVehiculo(vehiculo, propietario);

        propietarioRegistrado.agregarVehiculo(vehiculo);
        taller.registrarVehiculo(vehiculo);
    }

    public void cargarDatosIniciales() {
        List<Vehiculo> vehiculos = vehiculoDAO.obtenerVehiculos();

        for (Vehiculo vehiculo : vehiculos) {
            Propietario propietario = vehiculo.getPropietario();

            if (taller.buscarPropietario(propietario.getRut()) == null) {
                taller.registrarPropietario(propietario);
            }

            taller.cargarVehiculo(vehiculo);
        }
    }
}
