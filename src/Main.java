//Código creado por Viliam Mesa A. y Samuel Quintero E.
package main;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import parser.Parser;
import ui.BoardGUI;
import model.Board;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Parser parser = new Parser();

            while (true) {
                String fen = JOptionPane.showInputDialog(
                        null,
                        "Por favor ingresa la cadena FEN:",
                        "FEN Parser",
                        JOptionPane.QUESTION_MESSAGE
                );

                if (fen == null) break; // Cuando el usuario cancela
                fen = fen.trim();

                if (fen.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "El campo FEN está vacío.", "Error", JOptionPane.ERROR_MESSAGE);
                    continue;
                }

                try {
                    char[][] boardArray = parser.parseFEN(fen);
                    Board board = new Board(boardArray);

                    BoardGUI gui = new BoardGUI(board.getBoard());
                    gui.setVisible(true);

                } catch (IllegalArgumentException e) {
                    JOptionPane.showMessageDialog(
                            null,
                            "FEN inválido:\n" + e.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }

            JOptionPane.showMessageDialog(null, "Gracias por usar el FEN Parser. ¡Hasta pronto!");
        });
    }
}