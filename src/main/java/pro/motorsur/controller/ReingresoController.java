package pro.motorsur.controller;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import pro.motorsur.modelo.Vehiculo;
import pro.motorsur.service.TallerService;

public class ReingresoController {

    private TallerService tallerService;

    private ObservableList<Vehiculo> datosVehiculos;
    ObservableList<Vehiculo> entregados = FXCollections.observableArrayList();

    @FXML
    private Button btnCancelar;

    @FXML
    private TableColumn<Vehiculo, String> colEstado;

    @FXML
    private TableColumn<Vehiculo, String> colPatente;

    @FXML
    private TableColumn<Vehiculo, String> colPropietario;

    @FXML
    private TableColumn<Vehiculo, String> colTipo;

    @FXML
    private TableView<Vehiculo> tablaEntregados;

    public void setTallerService(TallerService tallerService) {
        this.tallerService = tallerService;
        cargarVehiculosEntregados();
    }

    public void setVehiculos(ObservableList<Vehiculo> datosVehiculos) {
        this.datosVehiculos = datosVehiculos;
    }

    @FXML
    public void initialize() {

        tablaEntregados.setItems(entregados);

        colPatente.setCellValueFactory(celda -> new ReadOnlyObjectWrapper<>(celda.getValue().getPatente()));
        colTipo.setCellValueFactory(celda -> new ReadOnlyObjectWrapper<>(celda.getValue().getClass().getSimpleName()));
        colPropietario.setCellValueFactory(celda -> new ReadOnlyObjectWrapper<>(celda.getValue().getPropietario().getNombreCompleto()));
        colEstado.setCellValueFactory(celda -> new ReadOnlyObjectWrapper<>(celda.getValue().getEstadoMantencion().toString()));
    }

    private void cargarVehiculosEntregados() {
        entregados.setAll(tallerService.obtenerVehiculosEntregados());
    }

    @FXML
    public void reingresar(){
        try {
            Vehiculo seleccionado = tablaEntregados.getSelectionModel().getSelectedItem();

            if (seleccionado == null) {
                throw new IllegalStateException("Seleccione un vehiculo");
            }

            tallerService.reingresarVehiculo(seleccionado);
            datosVehiculos.setAll(tallerService.obtenerVehiculos());
            entregados.remove(seleccionado);

        } catch (IllegalStateException e) {
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage(),"Operación no permitida");
        } catch (IllegalArgumentException e) {
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage(), "Datos inválidos");
        }
    }

    @FXML
    public void cancelar(){
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }

    private void mostrarMensaje(Alert.AlertType tipo, String mensaje, String titulo){
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }


}
