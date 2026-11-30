import turing.Executor;

public class Main {
    public static void main(String[] args) {
        System.out.println("Sum");
        Executor a = new Executor(Executor.makeProgram("data/sum.txt"));
        a.executeAll();
        System.out.println(a.getTape());
        System.out.println();

        System.out.println("Sub");
        a = new Executor(Executor.makeProgram("data/sub.txt"));
        a.executeAll();
        System.out.println(a.getTape());
        System.out.println();

        System.out.println("Mult");
        a = new Executor(Executor.makeProgram("data/mult.txt"));
        a.executeAll();
        System.out.println(a.getTape());
    }
}
