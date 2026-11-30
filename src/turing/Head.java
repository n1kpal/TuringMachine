package turing;

public class Head {
    private int position;
    private Tape tape;
    
    /**
     * Конструирует голову привязанную к ленте.
     * 
     * @param position стартовая позиция
     * @param tape лента к которой привязанна голова
     */
    public Head(int position, Tape tape) {
        this.position = position;
        this.tape = tape;
    }

    /**
     * Двигает голову в право.
     */
    public void moveRight() {
        position++;
    }

    /**
     * Двигает голову в лево.
     */
    public void moveLeft() {
        position--;
    }
    
    /**
     * Возвращет текущий символ или null если голова смотрит на пустую клетку.
     * 
     * @return текущий символ или null
     */
    public Character getChar() {
        return tape.cells.get(position);
    }

    /**
     * Устанавливает символ в текущую ячеку.
     * 
     * @param chr устанавливаемый символ
     */
    public void setChar(char chr) {
        if (chr != '_') {
            tape.cells.put(position, chr);
        }
    }

    /**
     * Возвращает текущую позицию.
     * 
     * @return текущая позиция
     */
    public int getPosition() {
        return position;
    }
}
