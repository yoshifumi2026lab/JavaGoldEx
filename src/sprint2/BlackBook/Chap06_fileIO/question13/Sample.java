package sprint2.BlackBook.Chap06_fileIO.question13;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Sample {
    public static void main(String[] args) throws Exception {
        System.out.println(">");
        Scanner scan = new Scanner(System.in);
        String name = scan.nextLine();

        Path p = Paths.get("fileIoSample", name);

        if (Files.exists(p) == false) {
            // FileAlreadyExistsException 操作によって既存パスを指定した場合
            Files.createFile(p);
        }

        System.out.println(Files.getLastModifiedTime(p));
        // UnsupportedOperationException WindowsではPOSIX属性が利用できない場合がある
        System.out.println(Files.getPosixFilePermissions(p));

        System.out.print("delet y/n? >");
        if ("y".equals(scan.nextLine())) {
            Files.delete(p);
            System.out.println("deleted");
        }
    }
}
