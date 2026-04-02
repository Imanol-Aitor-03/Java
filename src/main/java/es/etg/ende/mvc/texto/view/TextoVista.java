package es.etg.ende.mvc.texto.view;
import java.util.Scanner;

public class TextoVista {
    private static final String MSG = "Introduce un texto: ";
    Scanner sc = new Scanner(System.in);

    public String solicitarTexto(){
        System.out.print(MSG);
        return sc.nextLine();
    }

    public void mostrarTexto(String texto){
        System.out.println(texto);
    }
}