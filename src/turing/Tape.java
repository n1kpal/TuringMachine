package turing;

import java.util.HashMap;
import java.util.Collections;

public class Tape {
    HashMap<Integer, Character> cells;

    /**
     * Создает ленту из строки.
     * 
     * @param str строка для создания ленты
     */
    public Tape(String str) {
        cells = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            cells.put(i, str.charAt(i));
        }
    }

    @Override
    public String toString() {
        if (cells.isEmpty()) return "_";

        String res = "";
        Character cur = ' ';
        int max = Collections.max(cells.keySet());
        for (int i = Collections.min(cells.keySet()); i <= max; i++) {
            cur = cells.get(i);
            if (cur == null) {
                res += '_';
            } else {
                res += cur;
            }
        }

        return res;
    }
}
