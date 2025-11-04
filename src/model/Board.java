package model;

public class Board {

    private final char[][] board;

    public Board(char[][] board) {
        if (board == null || board.length != 8 || board[0].length != 8) {
            throw new IllegalArgumentException("El tablero debe ser una matriz 8x8.");
        }
        this.board = board;
    }

    public char[][] getBoard() {
        return board;
    }

    public void printBoard() {
        System.out.println("=== TABLERO DE AJEDREZ ===");
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("===========================");
    }

    public char getPiece(int row, int col) {
        if (row < 0 || row > 7 || col < 0 || col > 7) {
            throw new IndexOutOfBoundsException("Coordenadas fuera del rango del tablero.");
        }
        return board[row][col];
    }

    public void setPiece(int row, int col, char piece) {
        if (row < 0 || row > 7 || col < 0 || col > 7) {
            throw new IndexOutOfBoundsException("Coordenadas fuera del rango del tablero.");
        }
        board[row][col] = piece;
    }
}
