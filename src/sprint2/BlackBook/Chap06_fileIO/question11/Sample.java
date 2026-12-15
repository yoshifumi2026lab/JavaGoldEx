package sprint2.BlackBook.Chap06_fileIO.question11;

import java.io.FileInputStream;
import java.io.ObjectInput;
import java.io.ObjectInputStream;

public class Sample {
    public static void main(String[] args) throws Exception {
        ObjectInput in = new ObjectInputStream(new FileInputStream("emp.ser"));

        try (in) {
            Employee emp = (Employee) in.readObject();
            System.out.println(emp);
        }
    }
}
