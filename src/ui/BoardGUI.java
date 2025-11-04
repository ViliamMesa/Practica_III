package ui;
import javax.swing.*;
import java.awt.*;

public class BoardGUI extends JFrame {
    public BoardGUI(char[][] board) {
        setTitle("Práctica III - Tablero de Ajedrez");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(8, 8));
        setSize(640, 640);
        setLocationRelativeTo(null); // centrar
        setResizable(false);

        // Recorrer filas y columnas
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {

                // Crear celda
                JLabel cell = new JLabel(Character.toString(board[i][j]), SwingConstants.CENTER);
                cell.setFont(new Font("Serif", Font.PLAIN, 42)); // tamaño de pieza
                cell.setOpaque(true); // mostrar el color de fondo

                // Alternar colores
                if ((i + j) % 2 == 0) {
                    cell.setBackground(new Color(240, 217, 181)); // beige claro
                } else {
                    cell.setBackground(new Color(181, 136, 99)); // marrón oscuro
                }

                // Color del texto según la pieza
                if (Character.isUpperCase(board[i][j])) {
                    cell.setForeground(Color.WHITE);
                } else {
                    cell.setForeground(Color.BLACK);
                }

                add(cell);
            }
        }
        setJMenuBar(createMenuBar());
    }

    private javax.swing.JMenuBar createMenuBar() {
        javax.swing.JMenuBar menuBar = new javax.swing.JMenuBar();

        javax.swing.JMenu menuArchivo = new javax.swing.JMenu("Analizador Sintáctico");

        javax.swing.JMenuItem itemIngresarFen = new javax.swing.JMenuItem("Ingresar FEN...");
        itemIngresarFen.setAccelerator(
                javax.swing.KeyStroke.getKeyStroke(
                        java.awt.event.KeyEvent.VK_L,
                        java.awt.Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx()
                )
        );
        itemIngresarFen.addActionListener(e -> {
            String fen = javax.swing.JOptionPane.showInputDialog(
                    this,
                    "Ingresa la cadena FEN:",
                    "Nueva FEN",
                    javax.swing.JOptionPane.QUESTION_MESSAGE
            );
            if (fen == null) return;
            fen = fen.trim();
            if (fen.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "El campo FEN está vacío.",
                        "Error",
                        javax.swing.JOptionPane.ERROR_MESSAGE
                );
                return;
            }
            try {
                char[][] boardArray = new parser.Parser().parseFEN(fen);
                ui.BoardGUI nueva = new ui.BoardGUI(boardArray);
                nueva.setVisible(true);
            } catch (IllegalArgumentException ex) {
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "FEN inválido:\n" + ex.getMessage(),
                        "Error",
                        javax.swing.JOptionPane.ERROR_MESSAGE
                );
            }
        });

        javax.swing.JMenuItem itemSalir = new javax.swing.JMenuItem("Salir");
        itemSalir.addActionListener(e -> this.dispose());

        menuArchivo.add(itemIngresarFen);
        menuArchivo.addSeparator();
        menuArchivo.add(itemSalir);

        menuBar.add(menuArchivo);
        return menuBar;
    }

    /**
     * Método de prueba independiente
     */
    public static void main(String[] args) {
        // Ejemplo de tablero de prueba
        char[][] exampleBoard = {
                {'♜','♞','♝','♛','♚','♝','♞','♜'},
                {'♟','♟','♟','♟','♟','♟','♟','♟'},
                {' ',' ',' ',' ',' ',' ',' ',' '},
                {' ',' ',' ',' ',' ',' ',' ',' '},
                {' ',' ',' ',' ',' ',' ',' ',' '},
                {' ',' ',' ',' ',' ',' ',' ',' '},
                {'♙','♙','♙','♙','♙','♙','♙','♙'},
                {'♖','♘','♗','♕','♔','♗','♘','♖'}
        };

        SwingUtilities.invokeLater(() -> {
            BoardGUI gui = new BoardGUI(exampleBoard);
            gui.setVisible(true);
        });
    }
}