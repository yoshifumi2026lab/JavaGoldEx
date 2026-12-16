package sprint2.BlackBook.Chap08_Localize.question7;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * 
 * java -cp .\src\sprint2\BlackBook\Chap08_Localize\question7\out
 * sprint2.BlackBook.Chap08_Localize.question7.Sample
 * 
 * 
 * 
 * 下記は、JVM内部にシステムプロパティとして env=prod
 * java "-Denv=prod" -cp .\src\sprint2\BlackBook\Chap08_Localize\question7\out
 * sprint2.BlackBook.Chap08_Localize.question7.Sample
 * 
 * クラスパスは out フォルダ
 */
public class Sample {
    public static void main(String[] args) throws Exception {

        // JVMに登録されているシステムプロパティから "env" というキーの値を取得
        // 第2引数の "dev" はデフォルト値
        String env = System.getProperty("env", "dev");
        String fileName = "config-" + env + ".properties";
        Properties props = new Properties();

        try (InputStream in = Sample.class.getClassLoader()
                .getResourceAsStream(fileName)) {

            if (in == null) {
                throw new IllegalStateException("File not found: " + fileName);
            }

            props.load(in);

            System.out.println("環境: :" + env);
            System.out.println("language :" + props.getProperty("db.url"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
