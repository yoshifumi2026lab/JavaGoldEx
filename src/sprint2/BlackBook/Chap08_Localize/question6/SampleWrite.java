package sprint2.BlackBook.Chap08_Localize.question6;

import java.io.FileOutputStream;
import java.util.Properties;

public class SampleWrite {
    public static void main(String[] args) throws Exception {
        Properties props = new Properties();
        props.setProperty("username", "sample");
        props.setProperty("language", "ja");

        try (FileOutputStream out = new FileOutputStream(
                "src/sprint2/BlackBook/Chap08_Localize/question6/config.properties")) {
            props.store(out, "User settings");
        }
    }
}
