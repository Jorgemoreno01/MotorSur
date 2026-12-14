package pro.motorsur.modelo;

import java.time.Year;
import java.util.Objects;

public abstract class Vehiculo {

    // ATRIBUTOS OBLIGATORIOS DE CLASE -- EstadoMantencion Se crea del enum con estados predefinidos.

    private String marca;
    private String modelo;
    private int anioFabricacion;
    private int kilometraje;
    private String patente;
    private EstadoMantencion estadoMantencion = EstadoMantencion.RECIBIDO;

    // REFERENCIA DE PROPIETARIO
    private Propietario propietario;

    // CONSTRUCTOR INCIAL CON PARAMETROS DE ATRIBUTOS PARA HACERLOS OBLIGATORIOS DESDE EL INICIO
    public Vehiculo(String marca, String modelo, int anioFabricacion, int kilometraje) {
        setMarca(marca);
        setModelo(modelo);
        setAnioFabricacion(anioFabricacion);
        setKilometraje(kilometraje);
    }

    // GETTER DE PROPIETARIO -- METODO DE ASIGNACION SIN MODIFICADOR DE ACCESO
    public Propietario getPropietario() {
        return propietario;
    }

    public void asignarPropietario(Propietario propietario) {
        if (propietario == null){
            throw new IllegalArgumentException("El propietario no puede ser nulo");
        }
        if (this.propietario != null) {
            throw new IllegalStateException("El vehiculo ya tiene propietario");
        }
        this.propietario = propietario;
    }

    // GETTER Y SETTER CORRESPONDIENTES ADEMAS DE VALIDACIONES SEGUN LAR REGLAS DE NEGOCIO
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.isBlank() ) {
            throw new IllegalArgumentException("La marca no puede estar vacía");
        }
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("El modelo no puede estar vacío");
        }
        this.modelo = modelo;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) {
        if (anioFabricacion >= 1980 && anioFabricacion <= Year.now().getValue()) {
            this.anioFabricacion = anioFabricacion;
        } else {
            throw new IllegalArgumentException("El año debe estar entre 1980 y el actual.");
        }
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(int kilometraje) {
        if (kilometraje >= 0){
            this.kilometraje = kilometraje;
        } else {
            throw  new IllegalArgumentException("Kilometraje no puede ser negativo");
        }

    }

    public String getPatente() {
        return patente;
    }

    // SE CAMBIA A PROTEGIDO PARA QUE LAS SUBCLASES PUEDAN UTILIZARLO, PERO NO UNA CLASE EXTERNA PUEDA MODIFICAR LIBREMENTE
    protected void setPatente(String patente) {
        if (this.patente != null){
            throw new IllegalStateException("La patente ya fue asignada y no puede modificarse");
        }
        validarPatente(patente);
        this.patente = patente;
    }

    public EstadoMantencion getEstadoMantencion() {
        return estadoMantencion;
    }

    public void restaurarEstado(EstadoMantencion estadoMantencion) {
        if (estadoMantencion == null) {
            throw new IllegalArgumentException("El estado no puede ser nulo");
        }

        this.estadoMantencion = estadoMantencion;
    }

    /*  QUITADO PARA PASAR DE LOS ESTADOS DE MANERA CONTROLADA (evita pasar de un estado 1 a 3, sin pasar por el 2)
    public void setEstadoMantencion(EstadoMantencion estadoMantencion) {
        if (estadoMantencion == null) {
            throw  new IllegalArgumentException("Este estado no puede ser nulo");
        }
        this.estadoMantencion = estadoMantencion;
    }*/

    // METODO ABSTRACTO SIN CUERPO LAS HIJAS LE DARAN UN SENTIDO.
    public abstract double calcularCosto();

    public abstract void validarPatente(String patente);

    // METODO DEL PADRE CAMBIA EL ESTADO DE LOS VEHICULOS EN ORDEN
    public void avanzarEstado(){
        switch (estadoMantencion) {
            case RECIBIDO:
                estadoMantencion = EstadoMantencion.EN_PREPARACION;
                break;
            case EN_PREPARACION:
                estadoMantencion = EstadoMantencion.LISTO;
                break;
            case LISTO:
                throw new IllegalStateException("El vehículo esta listo para ser entregado");
            case ENTREGADO:
                throw new IllegalStateException("El vehículo ya fue entregado");
        }
    }

    public void iniciarNuevoMantenimiento(){
        switch (estadoMantencion) {
            case ENTREGADO:
                estadoMantencion = EstadoMantencion.RECIBIDO;
                break;
            default:
                throw new IllegalStateException("El vehículo debe estar ENTREGADO para iniciar un nuevo mantenimiento");
        }
    }

    // SOBREESCRITURA DEL METODO EQUALS (COMPARACION POR PATENTE)
    @Override
    public boolean equals(Object o) {
        if (o == this){
            return true;
        }
        if (!(o instanceof Vehiculo)) {
            return false;
        }
        Vehiculo otro = (Vehiculo) o;

        return Objects.equals(this.patente, otro.patente);
    }

    @Override
    public int hashCode() {
        return Objects.hash(patente);
    }

    void marcarComoEntregado(){
        if (estadoMantencion != EstadoMantencion.LISTO) {
            throw new IllegalStateException("El estado debe estar LISTO para ser entregado");
        }
        estadoMantencion = EstadoMantencion.ENTREGADO;
    }

    public EstadoMantencion obtenerSiguienteEstado() {
        switch (estadoMantencion) {
            case RECIBIDO:
                return EstadoMantencion.EN_PREPARACION;
            case EN_PREPARACION:
                return EstadoMantencion.LISTO;
            case LISTO:
                throw new IllegalStateException("El vehículo esta listo para ser entregado");
            case ENTREGADO:
                throw new IllegalStateException("El vehículo ya fue entregado");
        }
        throw new IllegalStateException("Estado de mantenimiento no reconocido");
    }
}
