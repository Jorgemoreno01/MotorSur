package pro.motorsur.modelo;

public class Motocicleta extends Vehiculo {

    // ATRIBUTOS PROPIOS DE MOTOCICLETA
    private int cilindrada;
    private TipoUso tipoUso;

    // CONSTRUCTOR DE CLASE MOTOCICLETA
    public Motocicleta(String marca, String modelo, int anioFabricacion, int kilometraje, String patente, int cilindrada, TipoUso tipoUso) {
        super(marca, modelo, anioFabricacion, kilometraje);
        setPatente(patente);
        setCilindrada(cilindrada);
        setTipoUso(tipoUso);
    }

    // GETTER Y SETTER CON SUS VALIDACIONES
    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        if (cilindrada >= 50 && cilindrada <= 2000){
            this.cilindrada = cilindrada;
        } else {
        throw new IllegalArgumentException("La cilindrada debe estar entre 50 y 2000");
        }
    }

    public TipoUso getTipoUso() {
        return tipoUso;
    }
    public void setTipoUso(TipoUso tipoUso) {
        if (tipoUso != null){
            this.tipoUso = tipoUso;
        } else{
        throw new IllegalArgumentException("El tipo de uso no debe ser nulo");
        }
    }

    // IMPLEMENTACION DE CALCULAR COSTO SEGUN LA REGLA DE NEGOCIO
    @Override
    public double calcularCosto() {
        if (getCilindrada() <= 250){
            return 28000;
        } else {
            return 35000;
        }
    }

    @Override
    public void validarPatente(String patente){
        if (patente == null  || !patente.matches("[A-Z]{3}[0-9]{2}")){
            throw new IllegalArgumentException("Formato de patente no valido");
        }
    }
}
