package turing;

import java.util.HashMap;

enum Direction {
    L, R, N
}

record StateChar(int state, Character chr) {
    @Override
    public String toString() {
        char displayChr = (chr == null) ? '_' : chr;
        return "(q" + state + ", " + displayChr + ")";
    }
}

record Command(int state, Character chr, Direction direction) {
    @Override
    public String toString() {
        char displayChr = (chr == null) ? '_' : chr;
        return "(q" + state + ", " + displayChr + ", " + direction + ")";
    }
}

public class CommandTable {
    HashMap<StateChar, Command> table;

    public CommandTable() {
        table = new HashMap<>();
    }

    /**
     * Добавляет элемент в таблицу,
     * возвращает true если ячейка не занята и false в противном случае.
     */
    public boolean Add(StateChar key, Command value) {
        if (table.keySet().contains(key)) {
            return false;
        }

        table.put(key, value);

        return true;
    }
}
