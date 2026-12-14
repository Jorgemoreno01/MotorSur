package pro.motorsur.controller;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import pro.motorsur.modelo.*;
import pro.motorsur.service.TallerService;


public class RegistroController {

    private TallerService tallerService;

    private ObservableList<Vehiculo> datosVehiculos;

    @FXML
    private TextField txtNombrePropietario;

    @FXML
    private TextField txtRut;

    @FXML
    private TextField txtTelefono;

    @FXML
    private Button btnCancelar;

    @FXML
    private Button btnGuardar;

    @FXML
    private ComboBox<String> cbCombustible;

    @FXML
    private ComboBox<String> cbTipoUso;

    @FXML
    private ComboBox<String> cbTipoVehiculo;

    @FXML
    private VBox formAuto;

    @FXML
    private VBox formCamion;

    @FXML
    private VBox formMotocicleta;

    @FXML
    private TextField txtAnio;

    @FXML
    private TextField txtCapacidadCarga;

    @FXML
    private TextField txtCilindrada;

    @FXML
    private TextField txtEjes;

    @FXML
    private TextField txtKilometraje;

    @FXML
    private TextField txtMarca;

    @FXML
    private TextField txtModelo;

    @FXML
    private TextField txtPatente;

    @FXML
    private TextField txtPuertas;

    @FXML
    private void initialize() {
        cbTipoVehiculo.getItems().addAll("Auto", "Motocicleta", "Camión");
        cbCombustible.getItems().addAll("Gasolina", "Diésel", "Eléctrico");
        cbTipoUso.getItems().addAll("Urbano", "Deportivo", "Todoterreno");

        formCamion.setVisible(false);
        formMotocicleta.setVisible(false);
        formAuto.setVisible(false);

        formAuto.setManaged(false);
        formCamion.setManaged(false);
        formMotocicleta.setManaged(false);

        cbTipoVehiculo.setOnAction(event -> cambiarFormulario());

    }

    private void cambiarFormulario() {
        String tipoSeleccionado = cbTipoVehiculo.getValue();

        formAuto.setVisible(false);
        formAuto.setManaged(false);

        formCamion.setVisible(false);
        formCamion.setManaged(false);

        formMotocicleta.setVisible(false);
        formMotocicleta.setManaged(false);

        if (tipoSeleccionado == null) {
            return;
        }

        switch (tipoSeleccionado) {
            case "Auto":
                formAuto.setVisible(true);
                formAuto.setManaged(true);
                break;
            case "Motocicleta":
                formMotocicleta.setVisible(true);
                formMotocicleta.setManaged(true);
                break;
            case "Camión":
                formCamion.setVisible(true);
                formCamion.setManaged(true);
                break;
        }
        Stage ventana = (Stage) formAuto.getScene().getWindow();
        ventana.sizeToScene();
    }

    private Propietario crearPropietario() {
        String rut = txtRut.getText();
        String nombre =  txtNombrePropietario.getText();
        String telefono =  txtTelefono.getText();

        return new  Propietario(rut, nombre, telefono);
    }

    private Vehiculo crearVehiculo() {
        // TIPO SELECCIONADO
        String seleccionado = cbTipoVehiculo.getValue();

        if  (seleccionado == null) {
            throw new IllegalArgumentException("Debe seleccionar un tipo de vehiculo");
        }

        // ATRIBUTOS COMUNES
        String marca = txtMarca.getText();
        String modelo = txtModelo.getText();
        int anio = Integer.parseInt(txtAnio.getText());
        int kilometraje = Integer.parseInt(txtKilometraje.getText());
        String patente = txtPatente.getText();

        switch (seleccionado) {
            case "Auto":
                int puertas = Integer.parseInt(txtPuertas.getText());

                String combustibleTexto = cbCombustible.getValue();

                if (combustibleTexto == null) {
                    throw new IllegalArgumentException("Debe seleccionar un combustible");
                }

                Combustible combustible;

                if (combustibleTexto.equals("Diésel")) {
                    combustible = Combustible.DIESEL;
                } else if (combustibleTexto.equals("Eléctrico")) {
                    combustible = Combustible.ELECTRICO;
                } else {
                    combustible = Combustible.GASOLINA;
                }

                return new Auto(marca, modelo, anio,kilometraje,patente,puertas,combustible);

            case "Motocicleta":
                int cilindrada = Integer.parseInt(txtCilindrada.getText());

                String tipoUsoTexto = cbTipoUso.getValue();

                if (tipoUsoTexto == null) {
                    throw new IllegalArgumentException("Debe seleccionar un tipo de uso");
                }

                TipoUso tipoUso;

                if (tipoUsoTexto.equals("Todoterreno")){
                    tipoUso = TipoUso.TODO_TERRENO;
                } else {
                    tipoUso = TipoUso.valueOf(tipoUsoTexto.toUpperCase());
                }

                return new Motocicleta(marca, modelo, anio,kilometraje,patente,cilindrada,tipoUso);
            case "Camión":
                double capacidad =  Double.parseDouble(txtCapacidadCarga.getText());
                int ejes = Integer.parseInt(txtEjes.getText());

                return new Camion(marca, modelo, anio,kilometraje,patente,capacidad,ejes);
            default:
                throw new IllegalArgumentException("Debe seleccionar un tipo de vehiculo");
        }

    }

    @FXML
    private void registrar(){
        try {
            Vehiculo vehiculo = crearVehiculo();

            String rut = txtRut.getText();

            Propietario propietario = tallerService.buscarPropietario(rut);

            if (propietario == null){
                propietario = crearPropietario();
                tallerService.registrarPropietario(propietario);
            }


            tallerService.registrarVehiculo(propietario, vehiculo);

            datosVehiculos.setAll(tallerService.obtenerVehiculos());

            Stage ventana = (Stage) btnGuardar.getScene().getWindow();

            mostrarMensaje(Alert.AlertType.INFORMATION, "Registro exitoso", "El vehículo fue registrado correctamente");
            ventana.close();
        } catch (NumberFormatException e){
            mostrarMensaje(Alert.AlertType.ERROR, "Datos inválidos", "debes registrar valores númericos");

        } catch (IllegalArgumentException e){
            mostrarMensaje(Alert.AlertType.ERROR, "Error de validación", e.getMessage());

        }
    }


    public void setDatosVehiculos(ObservableList<Vehiculo> datosVehiculos) {
        this.datosVehiculos = datosVehiculos;
    }

    @FXML
    private void cancelar(){
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }

    private void mostrarMensaje(Alert.AlertType tipo, String titulo, String mensaje){
        Alert alerta = new Alert(tipo);

        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    public void setTallerService(TallerService tallerService) {
        this.tallerService = tallerService;
    }
}
