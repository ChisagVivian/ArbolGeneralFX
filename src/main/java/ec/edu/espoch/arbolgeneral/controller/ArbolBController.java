package ec.edu.espoch.arbolgeneral.controller;

import ec.edu.espoch.arbolgeneral.model.*;
import ec.edu.espoch.arbolgeneral.view.*;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;

public class ArbolBController {

    @FXML private TextField txtCedula;
    @FXML private TextField txtNombre;
    @FXML private TextField txtEdad;    
    @FXML private Label lblEstado;   
    @FXML private StackPane canvasHolder;
    
    private ArbolBCanva canvas;    
    private final ArbolBinario<Persona> arbol = new ArbolBinario<>();

    private void initialize() {
        canvas = new ArbolBCanva();
        canvasHolder.getChildren().add(canvas);
        refreshView();
    }

    @FXML
    private void insertar() {
    try {
        String cedula = txtCedula.getText();
        String nombre = txtNombre.getText();
        int edad = Integer.parseInt(txtEdad.getText());

        arbol.insertar(new Persona(cedula, nombre, edad));
        lblEstado.setText("Persona insertada correctamente");

        refreshView();

    } catch (NumberFormatException e) {
        lblEstado.setText("Edad inválida");
    }
}


    @FXML
    private void mostrarInorden() {
    lblEstado.setText("Inorden: " + arbol.inordenLista());
    }

   @FXML
    private void mostrarPreorden() {
    lblEstado.setText("Preorden: " + arbol.preordenLista());
    }

   @FXML
   private void mostrarPostorden() {
    lblEstado.setText("Postorden: " + arbol.postordenLista());
   }

    
    @FXML
    private void buscar() {
    String cedula = txtCedula.getText();

    if (cedula == null || cedula.isEmpty()) {
        lblEstado.setText("Ingrese una cédula para buscar");
        return;
    }

    Persona p = new Persona(cedula, "", 0);
    boolean encontrado = arbol.buscar(p);

    if (encontrado) {
        lblEstado.setText("Persona encontrada");
    } else {
        lblEstado.setText("Persona NO encontrada");
    }
}
    @FXML
    private void contarNodos() {
    int cantidad = arbol.contarNodos();
    lblEstado.setText("Cantidad de nodos: " + cantidad);
}
    @FXML
    private void mostrarAltura() {
    int h = arbol.altura();
    lblEstado.setText("Altura del árbol: " + h);
}


    private void refreshView() {
        canvas.setArbol(arbol);
        canvas.render();
    }
}