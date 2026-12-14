package sprint2.BlackBook.Chap06_fileIO.question8;

import java.io.Console;

public class Sample {
    public static void main(String[] args) {
        Console console = System.console();
        String str = console.readLine();
        System.out.print(str);
    }
}
