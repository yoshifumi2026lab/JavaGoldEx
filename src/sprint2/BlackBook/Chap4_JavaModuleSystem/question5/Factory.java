package sprint2.BlackBook.Chap4_JavaModuleSystem.question5;

import com.sample.value.core.Item;

public class Factory {

    public static Object create() {
        return new Item("apple", 100);
    }
}