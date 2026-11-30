package turing;

public class Program {
    CommandTable table;
    Tape tape;
    Head head;
    int startState;
    int finishState;

    public Program(CommandTable table, Tape tape, int position, int startState, int finishState) {
        this.table = table;
        this.tape = tape;
        this.head = new Head(position, tape);
        this.startState = startState;
        this.finishState = finishState;
    }

    /**
     * Возвращает команду из таблицы по заданному состоянию и текущему символу.
     * 
     * @param state состояние
     * @return команда
     */
    public Command getCommand(int state) {
        Character chr = head.getChar();
        if (chr == null) {
            chr = '_';
        }

        return table.table.get(new StateChar(state, chr));
    }
}
