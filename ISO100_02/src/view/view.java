package view;

import control.control;
import javax.swing.JOptionPane;

public class view {

    public static void main(String[] args) {
        control control = new control();
        
        String texto = JOptionPane.showInputDialog("Digite o texto a ser dividido (use ';' como delimitador):");
        
        if (texto != null && !texto.isEmpty()) {
            int quantidade = control.contarPartes(texto);
            
            JOptionPane.showMessageDialog(null, "O texto possui " + quantidade + " partes.");
        } else {
            JOptionPane.showMessageDialog(null, "Texto inválido. Por favor, insira um texto válido.");
        }
    }
}