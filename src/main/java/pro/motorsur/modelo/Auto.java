package pro.motorsur.modelo;

public class Auto extends Vehiculo {

    // ATRIBUTOS PROPIOS DE VEHICULOS
    private int cantidadPuertas;
    private Combustible combustible;

    // CONSTRUCTOR HEREDA ATRIBUTOS DEL PADRE Y OBTIENE PROPIOS DE VEHICULO
    public Auto(String marca, String modelo, int anioFabricacion, int kilometraje, String patente, int cantidadPuertas,  Combustible combustible) {
        super(marca, modelo, anioFabricacion, kilometraje);
        setPatente(patente);
        setCantidadPuertas(cantidadPuertas);
        setCombustible(combustible);
    }
    // GETTER Y SETTER CON VALIDACIONES
    public int getCantidadPuertas() {
        return cantidadPuertas;
    }

    public void setCantidadPuertas(int cantidadPuertas) {
        if (cantidadPuertas <= 5 && cantidadPuertas >= 2) {
            this.cantidadPuertas = cantidadPuertas;
        } else {
            throw new IllegalArgumentException("La cantidad de puertas debe ser mayor o igual a 2 y menos o igual a 5");
        }
    }

    public Combustible getCombustible() {
        return combustible;
    }

    public void setCombustible(Combustible combustible) {
        if (combustible == null) {
            throw new IllegalArgumentException("El combustible no puede ser nulo");
        }
        this.combustible = combustible;
    }
    // METODO DECLARADO DEL PADRE CAMBIANDO EL COMPORTAMIENTO
    @Override
    public double calcularCosto() {
        switch (getCombustible()) {
            case GASOLINA:
                return 45000;
            case DIESEL:
                return 57000;
            case ELECTRICO:
                return 35000;

        }
        throw new IllegalArgumentException("No se puede determinar el costo");
    }

    @Override
    public void validarPatente(String patente) {
        if (patente == null || (!patente.matches("[A-Z]{4}[0-9]{2}") && !patente.matches("[A-Z]{2}[0-9]{4}"))) {
            throw new IllegalArgumentException("Formato de patente no valido");
        }

    }
}
