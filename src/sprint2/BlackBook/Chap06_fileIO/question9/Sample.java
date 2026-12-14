package sprint2.BlackBook.Chap06_fileIO.question9;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Sample {
    public static void main(String[] args) throws Exception {
        List<PostalCode> list = createList("postalcode.csv");
        list.forEach(System.out::println);
    }

    private static List<PostalCode> createList(String file) throws FileNotFoundException {
        List<PostalCode> list = new ArrayList<>();
        FileInputStream fis = new FileInputStream(file);
        Scanner scanner = new Scanner(fis);
        scanner.useDelimiter(",|\n");

        try (scanner) {
            while (scanner.hasNext()) {
                scanner.next();
                scanner.next();
                String code = scanner.next().replaceAll("\"", "");
                scanner.next();
                scanner.next();
                scanner.next();
                String pref = scanner.next().replaceAll("\"", "");
                String dist = scanner.next().replaceAll("\"", "");
                String town = scanner.next().replaceAll("\"", "");
                list.add(new PostalCode(code, pref, dist, town));
            }
        }
        return list;
    }
}
