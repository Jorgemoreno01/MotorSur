package pro.motorsur.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Taller {
    // CREACION DE UNA LISTA QUE TENDRA OBJETOS DE TIPO VEHICULO
    private List<Vehiculo> vehiculos;

    // CREACION DE UNA LISTA DE PROPIETARIOS
    private List<Propietario> propietarios;

    // INICIALIZADOR DE TALLER CON UNA LISTA VACIA
     public Taller(){
         this.vehiculos = new ArrayList<Vehiculo>();
         this.propietarios = new ArrayList<Propietario>();
     }

     // METODO GET DE LA LISTA PROPIETARIO
    public List<Propietario> getPropietarios() {
         return Collections.unmodifiableList(propietarios);
    }

     // METODO GET DE LA LISTA CON UNA LISTA QUE NO SE PUEDE MODIFICAR DESDE OTRAS CLASES
     public List<Vehiculo> getVehiculos(){
         return Collections.unmodifiableList(vehiculos);
     }

     // METODO QUE SOLO CUENTA CUANTOS AUTOS ESTAN DENTRO DE LA LISTA
     private int contarAutos(){
         int contador = 0;
         for(Vehiculo v : vehiculos){
             if (v instanceof Auto) {
                 contador++;
             }
         }
         return contador;
     }

     // METODO QUE CUENTA CUANTAS MOTOS ESTAN DENTRO DE LA LISTA
     private int contarMotocicletas(){
         int contador = 0;
         for(Vehiculo v : vehiculos){
             if (v instanceof Motocicleta) {
                 contador++;
             }
         }
         return contador;
     }

     // METODO QUE CUENTA CUANTOS CAMIONES ESTAN DENTRO DE LA LISTA
     private int contarCamiones(){
         int contador = 0;
         for(Vehiculo v : vehiculos){
             if (v instanceof Camion) {
                 contador++;
             }
         }
         return contador;
     }

     // METODO PRIVADO DE CLASE CONSULTA CUANTOS VEHICULOS DE DIFERENTES TIPOS SE ENCUENTRAN EN LA LISTA DEVUELVE UN BOOLEAN
     public boolean tieneCapacidad(Vehiculo vehiculo){
         int contadorAutos = contarAutos();
         int  contadorMotocicletas = contarMotocicletas();
         int   contadorCamiones = contarCamiones();

         if (vehiculo instanceof Auto){
            return contadorAutos < 10;
         } else if (vehiculo instanceof Motocicleta){
            return contadorMotocicletas < 6;
         }else if (vehiculo instanceof Camion){
             return contadorCamiones < 3;
         } else {
             return false;
         }
     }

     // METODO PUBLICO PARA REGISTRAR UN VEHICULO, CUENTA CON VALIDACIONES
     public void registrarVehiculo(Vehiculo vehiculo){
         if (vehiculo == null){
             throw new IllegalArgumentException("El vehículo no puede ser nulo");
         }
         if (vehiculo.getPropietario() == null){
             throw new IllegalArgumentException("El vehiculo debe tener un propietario");
         }
         if (vehiculo.getEstadoMantencion() != EstadoMantencion.RECIBIDO) {
             throw new IllegalStateException("El vehiculo debe ingresar en estado RECIBIDO");
         }
         for (Vehiculo v : vehiculos){
             if (v.getPatente().equals(vehiculo.getPatente())){
                 throw new IllegalArgumentException("La patente ya se encuentra registrada");
             }
         }
         if (!tieneCapacidad(vehiculo)){
             throw new IllegalArgumentException("La capacidad del taller esta al maximo");
         }

         this.vehiculos.add(vehiculo);
     }

     // METODO PARA ENTREGAR UN VEHICULO EN ESTADO ENTREGADO, SI ES SI LO QUITA DE LA LISTA
     public void entregarVehiculo(Vehiculo vehiculo){
         validarEntregaVehiculo(vehiculo);
         int indice = -1;

         for (int i = 0; i < this.vehiculos.size(); i++){
             if (this.vehiculos.get(i) == vehiculo){
                 indice = i;
                 break;
             }
         }

         vehiculo.marcarComoEntregado();

         vehiculos.remove(indice);
     }

     // METODO PARA INGRESAR UN VEHICULO DESPUES DE QUE YA FUE ENTREGADO
     public void reingresarVehiculo(Vehiculo vehiculo){
         if (vehiculo == null){
             throw new IllegalArgumentException("El vehiculo no puede ser nulo");
         }
         if (vehiculo.getPropietario() == null){
             throw new IllegalArgumentException("El vehiculo debe tener un propietario");
         }
         if (vehiculo.getEstadoMantencion() != EstadoMantencion.ENTREGADO){
             throw  new IllegalStateException("El vehiculo no tiene el estado correspondiente para ser re-ingresado");
         }
         for (Vehiculo v : vehiculos){
             if (v.getPatente().equals(vehiculo.getPatente())){
                 throw new IllegalArgumentException("La patente ya se encuentra registrado");
             }
         }
         if (!tieneCapacidad(vehiculo)){
             throw  new IllegalArgumentException("La capacidad del taller esta al maximo");
         }
         vehiculo.iniciarNuevoMantenimiento();
         vehiculos.add(vehiculo);
     }

     public Propietario buscarPropietario(String rut){
         if (rut == null){
             throw new IllegalArgumentException("El rut no puede ser nulo");
         }
         for (Propietario p : propietarios){
             if (p.getRut().equals(rut)){
                 return p;
             }
         }
         return null;
     }

     public void registrarPropietario(Propietario propietario){
         if (propietario == null){
             throw new IllegalArgumentException("El propietario no puede ser nulo");
         }
         if (buscarPropietario(propietario.getRut()) != null){
             throw new IllegalArgumentException("El propietario ya se encuentra registrado");
         }
         propietarios.add(propietario);
     }

     public List<Vehiculo> obtenerVehiculosEntregados(){
         List<Vehiculo> vehiculos = new ArrayList<>();
         for (Propietario p : propietarios){
             for (Vehiculo v : p.getVehiculos()){
                 if (v.getEstadoMantencion() == EstadoMantencion.ENTREGADO){
                     vehiculos.add(v);
                 }
             }
         }
         return Collections.unmodifiableList(vehiculos);
     }

    public void validarRegistroVehiculo(Vehiculo vehiculo){
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo");
        }

        if (vehiculo.getPropietario() != null) {
            throw new IllegalArgumentException("El vehículo ya tiene un propietario");
        }

        if (vehiculo.getEstadoMantencion() != EstadoMantencion.RECIBIDO) {
            throw new IllegalStateException("El vehículo debe ingresar en estado RECIBIDO");
        }

        for (Vehiculo v : vehiculos) {
            if (v.getPatente().equals(vehiculo.getPatente())) {
                throw new IllegalArgumentException("La patente ya se encuentra registrada");
            }
        }

        if (!tieneCapacidad(vehiculo)) {
            throw new IllegalStateException("La capacidad del taller está al máximo");
        }
    }

    public void validarEntregaVehiculo(Vehiculo vehiculo) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehiculo no puede ser nulo");
        }

        if (vehiculo.getEstadoMantencion() != EstadoMantencion.LISTO) {
            throw new IllegalStateException("El vehiculo no cuenta con el estado correspondiente para ser entregado");
        }

        boolean registrado = false;

        for (Vehiculo v : vehiculos) {
            if (v == vehiculo) {
                registrado = true;
                break;
            }
        }

        if (!registrado) {
            throw new IllegalArgumentException("El vehiculo no se encuentra registrado");
        }
    }

    public void cargarVehiculo(Vehiculo vehiculo) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo");
        }

        if (vehiculo.getPropietario() == null) {
            throw new IllegalArgumentException("El vehículo debe tener un propietario");
        }


        for (Vehiculo v : vehiculos) {
            if (v.getPatente().equals(vehiculo.getPatente())) {
                throw new IllegalArgumentException("La patente ya se encuentra registrada");
            }
        }

        if (vehiculo.getEstadoMantencion() == EstadoMantencion.ENTREGADO) {
            return;
        }

        if (!tieneCapacidad(vehiculo)) {
            throw new IllegalStateException("La capacidad del taller está al máximo");
        }

        vehiculos.add(vehiculo);
    }

    public void validarReingresoVehiculo(Vehiculo vehiculo) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo");
        }

        if (vehiculo.getPropietario() == null) {
            throw new IllegalArgumentException("El vehículo debe tener un propietario");
        }

        if (vehiculo.getEstadoMantencion() != EstadoMantencion.ENTREGADO) {
            throw new IllegalStateException("El vehículo debe estar ENTREGADO para reingresar");
        }

        for (Vehiculo v : vehiculos) {
            if (v.getPatente().equals(vehiculo.getPatente())) {
                throw new IllegalArgumentException("La patente ya se encuentra registrada");
            }
        }

        if (!tieneCapacidad(vehiculo)) {
            throw new IllegalStateException("La capacidad del taller está al máximo");
        }
    }
}
