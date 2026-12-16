package sprint2.BlackBook.Chap08_Localize.question6;

import java.io.FileInputStream;
import java.util.Properties;

public class SampleRead {
    public static void main(String[] args) throws Exception {
        Properties props = new Properties();

        try (FileInputStream in = new FileInputStream(
                "src/sprint2/BlackBook/Chap08_Localize/question6/config.properties")) {
            props.load(in);

            String userName = props.getProperty("username");
            String language = props.getProperty("language");

            System.out.println("userName :" + userName);
            System.out.println("language :" + language);
        }
    }
}
