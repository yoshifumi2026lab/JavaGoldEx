package sprint2.BlackBook.Chap4_JavaModuleSystem.question5;

import java.lang.reflect.Method;

public class Sample {
    public static void main(String[] args) throws Exception {
        Object obj = Factory.create();

        Class calzz = obj.getClass();

        Method[] methods = calzz.getDeclaredMethods();

        for (Method m : methods) {
            System.out.println(m.invoke(obj));
        }
    }
}
