package sprint2.BlackBook.Chap07_JDBC.question5;

/**
 * 
 * javac -d .\out .\src\sprint2\BlackBook\Chap07_JDBC\question5\MyProcedure.java
 * 
 * 
 * CREATE PROCEDURE hello_proc()
 * LANGUAGE JAVA
 * PARAMETER STYLE JAVA
 * EXTERNAL NAME 'sprint2.BlackBook.Chap07_JDBC.question5.MyProcedure.hello';
 * 
 * 
 * $env:DERBY_HOME = "C:\Java\db-derby-10.17.1.0-bin"
 * $env:CLASSPATH = "C:\project\JavaGoldEx\out"
 * cd $env:DERBY_HOME
 * java -jar .\lib\derbyrun.jar server start
 * 
 * 
 * java.sql.Statement はパラメータを受け取らないsql
 * 
 */
public class MyProcedure {
    public static void hello() {
        System.out.println("ストアドプロシージャー");
    }
}
