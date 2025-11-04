package parser;

import java.util.ArrayList;
import java.util.List;

public class Lexer {

    public List<String> tokenize(String fen) {
        List<String> tokens = new ArrayList<>();

        if (fen == null || fen.isEmpty()) return tokens;

        for (char c : fen.toCharArray()) {
            tokens.add(String.valueOf(c));
        }

        return tokens;
    }
}