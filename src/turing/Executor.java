package turing;

import java.util.Scanner;
import java.io.IOException;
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
    public boolean execute() {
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
     * @return true если завершился переходом на состояние завершения и false при попытке выполнить несуществующую команду.
     */
    public boolean executeAll() {
        while (curState != program.finishState) {
            if (!execute()) return false;
        }
        return true;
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
     *    q0      q1      q2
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
     * 
     * @param inputPath путь к входному файлу
     * @return объект Program сконструированный на основе содержания входного файла.
     */
    static public Program makeProgram(String inputPath) {
        try (Scanner scan = new Scanner(Path.of(inputPath))) {
            CommandTable table = new CommandTable();

            int quanitiStates = scan.nextInt();
            String alp = scan.next();
            int startState = scan.nextInt();
            scan.nextLine();
            scan.nextLine();
            scan.nextLine();

            String temp;
            char curChr;
            for (int i = 0; i <= alp.length(); i++) {
                curChr = scan.next().charAt(0);

                for (int j = 0; j < quanitiStates - 1; j++) {
                    temp = scan.next();
                    if (temp.equals("_")) {
                        continue;
                    }

                    StateChar curKey = new StateChar(j, curChr);
                    
                    int stateCom = Integer.parseInt(temp.substring(1));
                    char chrCom = scan.next().charAt(0);
                    Direction dir = Direction.L;

                    temp = scan.next();
                    if (temp.equals("L")) {
                        dir = Direction.L;
                    } else if (temp.equals("R")) {
                        dir = Direction.R;
                    } else if (temp.equals("N")) {
                        dir = Direction.N;
                    }

                    Command curCommand = new Command(stateCom, chrCom, dir);

                    table.Add(curKey, curCommand);
                }
            }

            return new Program(table, new Tape(scan.next()), scan.nextInt(), startState, quanitiStates - 1);

        } catch(IOException e) {
            System.err.println("Coldn't open input file");
            System.exit(1);
        }

        return null;
    }

    public String getTape() {
        return program.tape.toString();
    }
}
