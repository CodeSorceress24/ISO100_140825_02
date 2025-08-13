package control;

public class control {

    public int contarPartes(String texto) {
        String[] partes = texto.split(";");
        return partes.length;
    }
}