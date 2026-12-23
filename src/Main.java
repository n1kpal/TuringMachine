import turing.Executor;

import java.io.*;

public class Main {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.err.println("Incorrect arguments list");
            System.exit(1);
            return;
        }

        String inputPath = args[0];
        String outputPath = args[1];
        String logPath = args[2];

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
