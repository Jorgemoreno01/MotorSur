package pro.motorsur.modelo;

public class Camion extends Vehiculo{

    //ATRIBUTOS PROPIOS DE CAMION
    private double capacidadCarga;
    private int cantidadEjes;

    // CONSTRUCTOR DE CLASE CAMION
    public Camion(String marca, String modelo, int anioFabricacion, int kilometraje, String patente, double capacidadCarga, int cantidadEjes) {
        super(marca, modelo, anioFabricacion, kilometraje);
        setPatente(patente);
        setCapacidadCarga(capacidadCarga);
        setCantidadEjes(cantidadEjes);
    }
    // GETTER Y SETTER CON SUS VALIDACIONES DE NEGOCIO
    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(double capacidadCarga) {
        if (capacidadCarga > 0 && capacidadCarga <= 45) {
            this.capacidadCarga = capacidadCarga;
        } else {
            throw new IllegalArgumentException("La capacidad tiene que ser mayor a 0 y hasta 45");
        }
    }

    public int getCantidadEjes() {
        return cantidadEjes;
    }

    public void setCantidadEjes(int cantidadEjes) {
        if (cantidadEjes >= 2 && cantidadEjes <= 9) {
            this.cantidadEjes = cantidadEjes;
        } else {
            throw new IllegalArgumentException("La cantidad de ejes tiene que estar entre 2 y 9");
        }
    }
    // CALCULAR COSTO LOGICA DE CAMION
    @Override
    public double calcularCosto() {
        return 80000+(15000*getCantidadEjes());
    }

    @Override
    public void validarPatente(String patente) {
        if (patente == null ||(!patente.matches("[A-Z]{4}[0-9]{2}") && !patente.matches("[A-Z]{2}[0-9]{4}"))){
            throw new IllegalArgumentException("Formato de patente no valido");
        }

    }
}
