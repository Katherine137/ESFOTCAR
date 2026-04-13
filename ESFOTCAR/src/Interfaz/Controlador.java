package Interfaz;

import Hilos.MongoDBConnection;
import Hilos.Vehiculo;
import Hilos.VehiculoThread;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;


public class Controlador {
    @FXML private TextField txtC;
    @FXML private TextField txtMa;
    @FXML private TextField txtMo;
    @FXML private TextField txtP;
    @FXML private Label lblE;

    @FXML
    public void initialize() {
        txtC.setEditable(false);
        String u = MongoDBConnection.OUCodigo();
        txtC.setText(MongoDBConnection.OSCodigo(u));
    }
    @FXML
    public void guardarV(){

        if (txtC.getText().isEmpty() || txtMa.getText().isEmpty() || txtMo.getText().isEmpty() || txtP.getText().isEmpty()){
            lblE.setText("Error, Debes llenar todos los campos");
        }
        Vehiculo v = new Vehiculo(txtC.getText());
        v.setMarca(txtMa.getText());
        v.setModelo(txtMo.getText());
        try {
            v.setPrecio(Double.parseDouble(txtP.getText()));
        } catch (Exception e) {
            System.out.println("Precio inválido");
        }
        VehiculoThread  vt = new VehiculoThread(v, lblE, txtC, txtMa, txtMo, txtP);
        vt.start();
    }
}
