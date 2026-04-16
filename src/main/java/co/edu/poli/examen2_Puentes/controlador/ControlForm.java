package co.edu.poli.examen2_Puentes.controlador;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import co.edu.poli.examen2_Puentes.modelo.Seguro;
import co.edu.poli.examen2_Puentes.modelo.SeguroVehiculo;
import co.edu.poli.examen2_Puentes.modelo.SeguroVida;
import co.edu.poli.examen2_Puentes.modelo.Asegurado;
import co.edu.poli.examen2_Puentes.servicios.DAOSeguro;
import co.edu.poli.examen2_Puentes.servicios.DAOAsegurado;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.application.Platform;

public class ControlForm {

    @FXML
    private Button bttConsulta;
    @FXML
    private TextField txtTarjeta1;
    @FXML
    private TextArea txtAreaResultado;
    @FXML
    private Button bttCreacion;
    @FXML
    private TextField txtTarjeta2;
    @FXML
    private DatePicker datepk1;
    @FXML
    private ComboBox<Asegurado> cmbAsegurado;
    @FXML
    private RadioButton radio1; // Vehículo
    @FXML
    private RadioButton radio2; // Vida
    @FXML
    private ToggleGroup tipo;

    private DAOSeguro daoSeguro;
    private DAOAsegurado daoAsegurado;

    @FXML
    private void initialize() {
        daoSeguro = new DAOSeguro();
        daoAsegurado = new DAOAsegurado();

        datepk1.setValue(LocalDate.now());

        try {
            List<Asegurado> lista = daoAsegurado.readall();
            cmbAsegurado.getItems().setAll(lista);
        } catch (Exception e) {
            mostrarAlerta(e.getMessage());
        }

        txtTarjeta1.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal)
                validarSoloNumeros(txtTarjeta1);
        });

        txtTarjeta2.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal)
                validarSoloNumeros(txtTarjeta2);
        });
    }

    @FXML
    private void pressConsulta(ActionEvent event) {
        txtAreaResultado.setText("");

        if (!txtTarjeta1.getText().isBlank()) {
            try {
                Seguro s = daoSeguro.readone(txtTarjeta1.getText());

                if (s != null)
                    txtAreaResultado.setText(s.toString());
                else
                    mostrarAlerta("No existe el número de seguro");

            } catch (Exception e) {
                mostrarAlerta(e.getMessage());
            }
        } else {
            mostrarAlerta("Ingrese número de seguro");
        }
    }

    @FXML
    private void pressCreacion(ActionEvent event) {

        String numero = txtTarjeta2.getText().trim();
        if (numero.isEmpty()) {
            mostrarAlerta("⚠ Ingrese el número del seguro.");
            return;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String fechaExp = datepk1.getValue().format(formatter);

        Asegurado asegurado = cmbAsegurado.getValue();
        if (asegurado == null) {
            mostrarAlerta("⚠ Seleccione un asegurado.");
            return;
        }

        Seguro nuevo;

        if (radio1.isSelected()) {
            nuevo = new SeguroVehiculo(numero, fechaExp, true, asegurado, "Toyota");
        } else {
            nuevo = new SeguroVida(numero, fechaExp, true, asegurado, "Beneficiario");
        }

        try {
            String resultado = daoSeguro.create(nuevo);
            mostrarAlerta(resultado);

            if (resultado.startsWith("✔")) {
                limpiarFormCrear();
            }

        } catch (Exception e) {
            mostrarAlerta(e.getMessage());
        }
    }

    private void mostrarAlerta(String mensaje) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Resultado");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void limpiarFormCrear() {
        txtTarjeta2.clear();
        datepk1.setValue(null);
        cmbAsegurado.setValue(null);
        radio1.setSelected(true);
    }

    private void validarSoloNumeros(TextField txt) {
        String texto = txt.getText().trim();

        if (!texto.isBlank()) {
            if (!texto.matches("\\d+")) {
                txtAreaResultado.setText("");
                txt.setStyle("-fx-border-color: red;");
                mostrarAlerta("Solo números son permitidos!");
                txt.setText("");
                Platform.runLater(() -> txt.requestFocus());
            } else {
                txt.setStyle("");
            }
        } else {
            txt.setStyle("");
        }
    }
}