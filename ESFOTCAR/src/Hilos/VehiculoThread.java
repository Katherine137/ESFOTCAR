package Hilos;

import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;


public class VehiculoThread extends Thread {
    private Vehiculo v;
    private Label lbl;
    private TextField txtC, txtMa, txtMo, txtP;

    public VehiculoThread(Vehiculo v, Label lbl, TextField txtC, TextField txtMa, TextField txtMo, TextField txtP) {
        this.v = v;
        this.lbl = lbl;
        this.txtC = txtC;
        this.txtMa = txtMa;
        this.txtMo = txtMo;
        this.txtP = txtP;
    }

    @Override
    public void run() {
        if (MongoDBConnection.existeCodigo(v.getCodigo())) {
            Platform.runLater(() -> {
                lbl.setText("Error El código ya existe");
            });
            return;
        }
        Platform.runLater(() -> {
            lbl.setText("Procesando vehiculo");
        });
        MongoDBConnection.guardar(v);
        String u = MongoDBConnection.OUCodigo();
        String s = MongoDBConnection.OSCodigo(u);
        Platform.runLater(() -> {
            lbl.setText("Vehículo guardado en MongoDB: "
                    +v.getCodigo() + " "
                    +v.getMarca() + " "
                    + v.getModelo() + " "
                    + v.getPrecio());

            txtC.setEditable(false);
            txtC.setText(s);
            txtMa.clear();
            txtMo.clear();
            txtP.clear();
        });

    }
}
