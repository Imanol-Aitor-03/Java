package es.etg.ende.mvc.texto.controller;

import es.etg.ende.mvc.texto.view.TextoVista;
import es.etg.ende.mvc.texto.model.TextoModel;

public class TextoControlador {
    private TextoModel modelo;
    private TextoVista vista;
    private String texto;
    private String resultado;

    public TextoControlador(TextoModel modelo, TextoVista vista){
        this.modelo = modelo;
        this.vista = vista;
    }

    public void ejecutar(){
        texto = vista.solicitarTexto();
        resultado = modelo.transformarAMayusculas(texto);
        vista.mostrarTexto(resultado);
    }
}
