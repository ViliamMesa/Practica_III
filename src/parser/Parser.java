package parser;

public class Parser {

    public char[][] parseFEN(String fen) {
        if (fen == null || fen.trim().isEmpty()) {
            throw new IllegalArgumentException("FEN vacío.");
        }

        String[] parts = fen.trim().split("\\s+");
        if (parts.length != 6) {
            throw new IllegalArgumentException("FEN debe contener 6 campos, pero encontró: " + parts.length + ".");
        }

        String piecePlacement = parts[0];
        String sideToMove = parts[1];
        String castling = parts[2];
        String enPassant = parts[3];
        String halfmoveClock = parts[4];
        String fullmoveCounter = parts[5];

        // Este código es para validar las filas
        String[] ranks = piecePlacement.split("/");
        if (ranks.length != 8) {
            throw new IllegalArgumentException("El tablero debe tener 8 filas, pero tiene " + ranks.length + ".");
        }

        char[][] board = new char[8][8];

        for (int i = 0; i < 8; i++) {
            String rank = ranks[i];
            int col = 0;

            for (int j = 0; j < rank.length(); j++) {
                char c = rank.charAt(j);

                if (isDigit1to8(c)) {
                    int empty = c - '0';
                    if (col + empty > 8) {
                        throw new IllegalArgumentException("Demasiadas casillas en la fila " + (i + 1) + ".");
                    }
                    for (int k = 0; k < empty; k++) {
                        board[i][col++] = ' ';
                    }
                } else if (isPieceChar(c)) {
                    if (col >= 8) {
                        throw new IllegalArgumentException("Demasiadas casillas en la fila " + (i + 1) + ".");
                    }
                    board[i][col++] = convertToUnicode(c);
                } else {
                    throw new IllegalArgumentException("Carácter inválido '" + c + "' en la fila " + (i + 1) + ".");
                }
            }

            if (col != 8) {
                throw new IllegalArgumentException("Fila " + (i + 1) + " no tiene 8 casillas.");
            }
        }

        // Código para validar side to move
        if (!sideToMove.equals("w") && !sideToMove.equals("b")) {
            throw new IllegalArgumentException("Campo inválido 'side to move': '" + sideToMove + "'. Debe ser 'w' o 'b'.");
        }

        // Código para validar castling
        if (!castling.equals("-")) {
            boolean[] seen = new boolean[4]; // K Q k q
            for (int l = 0; l < castling.length(); l++) {
                char c = castling.charAt(l);
                int idx = switch (c) {
                    case 'K' -> 0;
                    case 'Q' -> 1;
                    case 'k' -> 2;
                    case 'q' -> 3;
                    default -> -1;
                };
                if (idx == -1) throw new IllegalArgumentException("Campo de enroque inválido: '" + castling + "'.");
                if (seen[idx]) throw new IllegalArgumentException("Carácter de enroque duplicado: '" + castling + "'.");
                seen[idx] = true;
            }
        }

        // Código para validar en passant
        if (!enPassant.equals("-")) {
            if (enPassant.length() != 2) {
                throw new IllegalArgumentException("Campo 'en passant' inválido: '" + enPassant + "'.");
            }
            char file = enPassant.charAt(0);
            char rankChar = enPassant.charAt(1);
            if (file < 'a' || file > 'h' || rankChar < '3' || rankChar > '6') {
                throw new IllegalArgumentException("Objetivo de en passant inválido: '" + enPassant + "'.");
            }
        }

        // Código para validar halfmove
        try {
            int half = Integer.parseInt(halfmoveClock);
            if (half < 0) {
                throw new IllegalArgumentException("Halfmove clock inválido (debe ser >= 0): '" + halfmoveClock + "'.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Halfmove clock inválido: '" + halfmoveClock + "'.");
        }

        // Código para validar fullmove
        try {
            int full = Integer.parseInt(fullmoveCounter);
            if (full < 1) {
                throw new IllegalArgumentException("Fullmove counter inválido (debe ser >= 1): '" + fullmoveCounter + "'.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Fullmove counter inválido: '" + fullmoveCounter + "'.");
        }

        return board;
    }

    private boolean isPieceChar(char c) {
        return "PNBRQKpnbrqk".indexOf(c) >= 0;
    }

    private boolean isDigit1to8(char c) {
        return c >= '1' && c <= '8';
    }

    private char convertToUnicode(char c) {
        return switch (c) {
            case 'P' -> '♙';
            case 'N' -> '♘';
            case 'B' -> '♗';
            case 'R' -> '♖';
            case 'Q' -> '♕';
            case 'K' -> '♔';
            case 'p' -> '♟';
            case 'n' -> '♞';
            case 'b' -> '♝';
            case 'r' -> '♜';
            case 'q' -> '♛';
            case 'k' -> '♚';
            default -> ' ';
        };
    }
}