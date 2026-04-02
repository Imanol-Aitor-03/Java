package es.etg.ende.mvc;

import es.etg.ende.mvc.texto.controller.TextoControlador;
import es.etg.ende.mvc.texto.model.TextoModel;
import es.etg.ende.mvc.texto.view.TextoVista;

// Dev: Aitor

public class Main {
    public static void main(String[] args) {
        TextoVista vista = new TextoVista();
        TextoModel modelo = new TextoModel();
        TextoControlador controlador = new TextoControlador(modelo, vista);
        controlador.ejecutar();
    }
}