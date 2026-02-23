package com.mycompany.naturales;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;

public class PrimaryController {
    @FXML private Button contar;
    @FXML private Label cantidadclicks;
    @FXML private Label tecla;
    @FXML private Pane arrastra;
            
    private int contarclicks = 0;
    private int contartecla = 0;
    @FXML
    private void crearPDF() throws IOException {
        App.setRoot("secondary");
    }
    
    @FXML
    public void initialize() {
        contar.setOnMouseClicked(e -> {
            contarclicks++;
            cantidadclicks.setText("Clicks: " + contarclicks);
        });
        
        contar.setOnKeyPressed(e -> {
            contartecla++;
            tecla.setText("Pulsada tecla: " + e.getCode());
        });
        arrastra.setOnDragDetected(e -> {
            arrastra.startFullDrag();
            e.consume();
        });
        arrastra.setOnMouseDragEntered(e -> {
            arrastra.setStyle("-fx-background-color: red;");
        });
        arrastra.setOnMouseDragExited(e -> {
            arrastra.setStyle("-fx-background-color: black;");
        });
    }  
}
