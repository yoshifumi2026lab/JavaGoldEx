package sprint2.BlackBook.Chap06_fileIO.question11;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class Sample2 {
    public static void main(String[] args) throws Exception {
        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("emp.ser"));

        try (out) {
            Employee emp = new Employee("sample", "0312645678");
            out.writeObject(emp);
        }
    }
}
