package sprint2.BlackBook.Chap06_fileIO.question8;

import java.io.Console;

/**
 * 
 * readPassword()の戻り値の型はchar[]
 */
public class UsePassword {
    public static void main(String[] args) {
        Console console = System.console();
        char[] password = console.readPassword();
        System.out.println(String.valueOf(password));
    }
}
