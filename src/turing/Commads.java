package turing;

import java.util.HashMap;

record StateChar(String state, Character chr) {}
record Command(String state, Character chr, Character move) {}

class CommandTable {
    HashMap<StateChar, Command> table;

    public CommandTable() {
        table = new HashMap<>();
    }

    public boolean Add(StateChar key, Command value) {
        if (table.keySet().contains(key)) {
            return false;
        }

        table.put(key, value);

        return true;
    }
}
