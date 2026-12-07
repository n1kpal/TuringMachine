import turing.Executor;

import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Введите входной файл");
        String inputPath = scan.next();

        System.out.println("Введите выходной файл");
        String outputPath = scan.next();

        System.out.println("Куда записывать протокол работы? (введите 'console' или путь файла)");
        String logPath = scan.next();

        scan.close();

        try {
            Executor a = new Executor(Executor.makeProgram(inputPath));
            
            PrintWriter stream;
            if (logPath.equals("console")) {
                stream = new PrintWriter(System.out);
            } else {
                stream = new PrintWriter(new FileOutputStream(logPath));
            }
            a.executeAll(stream);

            a.printTapeInConsole();
            a.saveRes(outputPath);
        } catch (Exception e) {
            String errorMessage = "Ошибка: " + e.getMessage();
            System.err.println(errorMessage);
            writeToFile(outputPath, errorMessage);
        }
    }

    private static void writeToFile(String outputPath, String text) {
        try (PrintWriter out = new PrintWriter(outputPath)) {
            out.println(text);
        } catch (IOException ioException) {
            System.err.println("Не удалось записать сообщение в файл " + outputPath + ": " + ioException.getMessage());
        }
    }
}

/*
data/input/sum.txt
data/output/sum_res.txt
data/log/log.txt
 */