package turing;

import java.util.Scanner;
import java.io.*;
import java.nio.file.Path;

public class Executor {
    Program program;
    int curState;

    public Executor(Program program) {
        this.program = program;
        curState = program.startState;
    }

    /**
     * Выполняет одну команду,
     * если находится в состоянии завершения то ничего не делает возвращая true.
     * 
     * @return true в случае упеха и false если такой команды нет
     */
    private boolean execute() {
        if (curState == program.finishState) return true;
        Command curCommand = program.getCommand(curState);
        if (curCommand == null) return false;

        curState = curCommand.state();
        program.head.setChar(curCommand.chr());

        if (curCommand.direction() == Direction.R) {
            program.head.moveRight();
        } else if (curCommand.direction() == Direction.L) {
            program.head.moveLeft();
        }

        return true;
    }

    /**
     * Выполняет программу пока не перейдет в состояние завершения.
     * 
     * @throws IllegalStateException если произошла попытка выполнения несуществующей команды
     */
    public void executeAll(PrintWriter stream) {
        stream.println("Шаг 0:");
        stream.println(program.tape.toStringLog(program.head.getPosition()));
        stream.println();

        int cnt = 0;
        while (curState != program.finishState) {
            cnt++;
            
            Character curChar = program.head.getChar();
            if (curChar == null) curChar = '_';

            StateChar key = new StateChar(curState, curChar);
            Command com = program.table.table.get(key);
            stream.println("Шаг " + cnt + ":");
            if (com != null) {
                stream.println(key.toString() + " -> " + com.toString());
            } else {
                stream.println(key.toString() + " -> _");
            }

            if (!execute()) {
                curChar = program.head.getChar();
                char displayChar = (curChar == null) ? '_' : curChar;
                stream.println("не найдена команда для состояния q" + curState + " и символа '" + displayChar + "'");
                stream.println(program.tape.toString());
                stream.flush();
                throw new IllegalStateException("не найдена команда для состояния q" + curState + " и символа '" + displayChar + "'");
            }

            stream.println(program.tape.toStringLog(program.head.getPosition()));
            stream.println();
        }
        stream.println("Программа успешно выполнена");
        stream.println(program.tape.toString());
        stream.flush();
    }


    /**
     * Создает программу из текстового файла путь которого передается в качестве строки. Входной файл должен иметь
     * следующее содержание:
     *     Первая строка содержит единственное число - количество состояний (включая состояние завершения).
     *     Вторая строка содержит алфавит программы в виде набора символов НЕ разделенных ничем.
     *     Третья строка содержит начальное состояние.
     *     Четвертая строка пуста.
     *     Далее описанна таблица команд в котороый строки - символы (строка пустого символа присутствует), а столбцы состояния (столбец состояния завершения отсутствует).
     *     Каждая клетка таблицы содержит символ {@code '_'} при отсутствии команды и команду вида (qn a R/L/N) где qn - n-ое состояние, a - символ из алфавита (или пустой), R/L/N - сдвиг влево/вправо/никуда.
     *     После таблицы идет пустая строка.
     *     Далее строка содержит строку ленту где пустой символ - {@code '_'}.
     *     Последняя строка содержит начальную позицию головы на ленте (в переданной строке индексация позиций начинается с нуля).
     *     
     * Пример ввода:
     * <pre>
     * ==========================
     * 4
     * 1+=a
     * 0
     *
     *     q0      q1      q2
     * 1   q1 a R  q1 1 R  q2 1 L
     * +   q0 + R  q1 + R  q2 + L
     * =   q3 = N  q1 = R  q2 = L
     * a   _       _       q0 1 R
     * _   _       q2 1 L  _
     *
     * 111+11=
     * 0
     * ==========================
     * </pre>
     * Порядок столбцов обязательно должен быть таким как в примере.
     * Для завершения программы нужно перевести исполнителя в самое посследнее состояние.
     * Для обозначения пустого символа используется '_'.
     * 
     * @param inputPath путь к входному файлу
     * @return объект Program сконструированный на основе содержания входного файла.
     */
    static public Program makeProgram(String inputPath) {
        try (Scanner scan = new Scanner(Path.of(inputPath))) {
            CommandTable table = new CommandTable();

            int quanitiStates = scan.nextInt();
            if (quanitiStates <= 0) {
                throw new IllegalArgumentException("Количество состояний должно быть больше 0");
            }

            String alp = scan.next();
            String validChars = alp + "_";

            int startState = scan.nextInt();
            if (startState < 0 || startState >= quanitiStates) {
                throw new IllegalArgumentException("Начальное состояние " + startState + " вне диапазона [0, " + (quanitiStates - 1) + "]");
            }

            scan.nextLine();
            scan.nextLine();
            scan.nextLine();

            String temp;
            char curChr;
            for (int i = 0; i <= alp.length(); i++) {
                temp = scan.next();
                if (temp.length() != 1 || validChars.indexOf(temp.charAt(0)) == -1) {
                    throw new IllegalArgumentException("Символ '" + temp + "' отсутствует в алфавите");
                }
                curChr = temp.charAt(0);

                for (int j = 0; j < quanitiStates - 1; j++) {
                    temp = scan.next();
                    if (temp.equals("_")) {
                        continue;
                    }

                    StateChar curKey = new StateChar(j, curChr);

                    int stateCom = Integer.parseInt(temp.substring(1));
                    if (stateCom < 0 || stateCom >= quanitiStates) {
                        throw new IllegalArgumentException("Состояние " + stateCom + " вне диапазона [0, " + (quanitiStates - 1) + "]");
                    }

                    temp = scan.next();
                    if (temp.length() != 1 || validChars.indexOf(temp.charAt(0)) == -1) {
                        throw new IllegalArgumentException("Символ '" + temp + "' отсутствует в алфавите");
                    }
                    char chrCom = temp.charAt(0);

                    Direction dir;
                    temp = scan.next();
                    if (temp.equals("L")) {
                        dir = Direction.L;
                    } else if (temp.equals("R")) {
                        dir = Direction.R;
                    } else if (temp.equals("N")) {
                        dir = Direction.N;
                    } else {
                        throw new IllegalArgumentException("Неизвестное направление сдвига: " + temp);
                    }

                    Command curCommand = new Command(stateCom, chrCom, dir);

                    table.Add(curKey, curCommand);
                }
            }

            String tapeStr = scan.next();
            for (int i = 0; i < tapeStr.length(); i++) {
                if (validChars.indexOf(tapeStr.charAt(i)) == -1) {
                    throw new IllegalArgumentException("Символ '" + tapeStr.charAt(i) + "' отсутствует в алфавите");
                }
            }

            return new Program(table, new Tape(tapeStr), scan.nextInt(), startState, quanitiStates - 1);

        } catch (IOException e) {
            System.err.println("Не получилось открыть файл " + inputPath);
            System.exit(1);
        }

        return null;
    }

    /**
     * В виде строки возвращает текущее состояние ленты.
     * 
     * @return лента в виде строки
     */
    public String getTape() {
        return program.tape.toString();
    }

    /**
     * Выводит ленту в консоль.
     */
    public void printTapeInConsole() {
        System.out.println(getTape());
    }

    /**
     * Выводит ленту в указанный файл.
     */
    public void saveRes(String outputPath) {
        try (PrintWriter out = new PrintWriter(outputPath)) {            
            out.println(getTape());
        } catch (IOException e) {
            System.err.println("Не получилось записать файл: " + e.getMessage());
        }
    }
}
