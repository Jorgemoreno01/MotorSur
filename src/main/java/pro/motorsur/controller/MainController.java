package pro.motorsur.controller;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import pro.motorsur.Main;
import pro.motorsur.dao.PropietarioDAO;
import pro.motorsur.dao.VehiculoDAO;
import pro.motorsur.modelo.EstadoMantencion;
import pro.motorsur.modelo.Taller;
import pro.motorsur.modelo.Vehiculo;
import pro.motorsur.controller.ReingresoController;
import pro.motorsur.service.TallerService;

import java.io.IOException;

public class MainController {

    private final VehiculoDAO vehiculoDAO = new VehiculoDAO();

    private final Taller taller = new Taller();

    private final PropietarioDAO propietarioDAO = new PropietarioDAO();

    private final TallerService tallerService = new TallerService(taller, propietarioDAO, vehiculoDAO);

    private ObservableList<Vehiculo> datosVehiculos = FXCollections.observableArrayList();

    @FXML
    private Button btnAvanzarEstado;

    @FXML
    private Button btnEntregar;

    @FXML
    private Button btnRegistrar;

    @FXML
    private TableView<Vehiculo> tablaVehiculos;

    @FXML
    private TableColumn<Vehiculo, Double> colCosto;

    @FXML
    private TableColumn<Vehiculo, String> colMarca;

    @FXML
    private TableColumn<Vehiculo, String> colModelo;

    @FXML
    private TableColumn<Vehiculo, String> colPatente;

    @FXML
    private TableColumn<Vehiculo, String> colTipo;

    @FXML
    private TableColumn<Vehiculo, EstadoMantencion> colEstado;

    @FXML
    private void initialize(){
        tablaVehiculos.setItems(datosVehiculos);
        colPatente.setCellValueFactory(new PropertyValueFactory<>("patente"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estadoMantencion"));
        colTipo.setCellValueFactory(celda -> new ReadOnlyStringWrapper(celda.getValue().getClass().getSimpleName()));
        colCosto.setCellValueFactory(celda -> new ReadOnlyObjectWrapper<>(celda.getValue().calcularCosto()));
        try {
            tallerService.cargarDatosIniciales();
            datosVehiculos.setAll(tallerService.obtenerVehiculos());
        } catch (RuntimeException e){
            mostrarMensaje(Alert.AlertType.ERROR, "No fue posible conectar con la base de datos o consultar sus tablas. - Verifica que Oracle esté disponible y que la base de datos esté configurada.","Error de conexión");
        }
    }

    @FXML
    private void abrirFormulario() throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("/pro/motorsur/view/registro-view.fxml"));

        Parent root = loader.load();

        RegistroController controller = loader.getController();

        controller.setTallerService(tallerService);
        controller.setDatosVehiculos(datosVehiculos);

        Stage stage = new Stage();
        stage.setTitle("Registrar vehículo");
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    private void entregarVehiculo(){
        try {
            Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();

            if (seleccionado == null) {
                throw new IllegalArgumentException("Debe seleccionar un vehículo");
            }
            if (seleccionado.getEstadoMantencion() != EstadoMantencion.LISTO) {
                throw new IllegalArgumentException("El vehículo todavía no está listo para ser entregado");
            }


            tallerService.entregarVehiculo(seleccionado);

            datosVehiculos.setAll(tallerService.obtenerVehiculos());


            mostrarMensaje(Alert.AlertType.INFORMATION,"Se ha entregado el vehiculo exitosamente","Entrega exitosa");
        } catch (IllegalArgumentException e) {
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage(),"Error de entrega");
        }
    }

    @FXML
    private void avanzarEstado(){
        try {
            Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();

            if (seleccionado == null) {
                throw new IllegalArgumentException("Debe seleccionar un vehiculo");
            }

            tallerService.avanzarEstado(seleccionado);
            datosVehiculos.setAll(tallerService.obtenerVehiculos());

            mostrarMensaje(Alert.AlertType.INFORMATION, "El estado se a modificado con exito", "Cambio de estado");
        } catch (IllegalArgumentException e) {
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage(),"Error de selección");
        } catch (IllegalStateException e) {
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage(),"Error de estado");
        }
    }

    private void mostrarMensaje(Alert.AlertType tipo, String mensaje, String titulo){
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    @FXML
    private void abrirVentanaReingreso() throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("/pro/motorsur/view/reingreso-view.fxml"));

        Parent root = loader.load();

        ReingresoController controller = loader.getController();

        controller.setTallerService(tallerService);
        controller.setVehiculos(datosVehiculos);

        Stage stage = new Stage();
        stage.setTitle("Reingreso vehículo");
        stage.setScene(new Scene(root));
        stage.show();
    }
}
