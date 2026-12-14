package pro.motorsur.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Propietario {

    // ATRIBUTOS DE PROPIETARIO
    private String rut;
    private String nombreCompleto;
    private String numeroTelefono;
    private List<Vehiculo> vehiculos;

    // CONSTRUCTOR DE PROPIETARIO
    public Propietario(String rut, String nombreCompleto, String numeroTelefono) {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setNumeroTelefono(numeroTelefono);
        vehiculos = new ArrayList<>(); // SE CREA UNA LISTA AL MOMENTO DE INICIALIZAR UN PROPIETARIO
    }

    // GETTER Y SETTER DE LOS ATRIBUTOS APLICANDO VALIDACIONES
    public String getRut() {
        return rut;
    }
    public void setRut(String rut) {
        if (rut != null && !rut.isBlank()) {
            this.rut = rut;
        } else {
            throw  new IllegalArgumentException("El rut no puede estar vacio");
        }
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto != null && !nombreCompleto.isBlank() && nombreCompleto.length() >= 3) {
            this.nombreCompleto = nombreCompleto;
        } else {
            throw new IllegalArgumentException("El nombre completo no puede estar vacio");
        }
    }

    public String getNumeroTelefono() {
        return numeroTelefono;
    }

    public void setNumeroTelefono(String numeroTelefono) {
        if (numeroTelefono != null && numeroTelefono.matches("\\d{9}")) { // VALIDA QUE EL NUMERO INGRESADO TENGA 9 DIGITOS
            this.numeroTelefono = numeroTelefono;
        } else {
            throw new IllegalArgumentException("El numero de telefóno debe tener exactamente 9 dígitos");
        }
    }

    // YA NO SE PUEDE AGREGAR Y MODIFICAR LA LISTA DESDE FUERA SOLO ATRAVES DE SUS METODOS
    public List<Vehiculo> getVehiculos() {
        return Collections.unmodifiableList(vehiculos);
    }

    //public void setVehiculos(List<Vehiculo> vehiculos) {} NO SE NECESITA AL NO QUERER REEMPLAZAR LA LISTA

    // METODO PARA AGREGAR UN VEHICULO A UN PROPIETARIO CON RESTRICCION DE 3 VEHICULOS POR PROPIETARIO
    public void agregarVehiculo(Vehiculo vehiculo) {
        validarVehiculo(vehiculo);

        vehiculo.asignarPropietario(this);
        vehiculos.add(vehiculo);
    }
    public void validarVehiculo(Vehiculo vehiculo) {
        if (vehiculo == null) {
            throw   new IllegalArgumentException("El vehiculo no puede ser nulo");
        }
        if (vehiculos.size() >= 3){
            throw new IllegalArgumentException("Solo puede tener 3 vehiculos por propietario");
        }
        for (Vehiculo v: vehiculos) {
            if (v.getPatente().equals(vehiculo.getPatente())) {
                throw new IllegalArgumentException("La patente del vehiculo existe en el sistema");
            }
        }
    }
}
