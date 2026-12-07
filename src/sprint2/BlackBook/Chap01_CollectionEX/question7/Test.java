package sprint2.BlackBook.Chap01_CollectionEX.question7;

/*
*   要点
*   Javaでは、別のクラスを継承していないクラスは、自動的に Object を継承する。
*
*/
public class Test<T> {

    T value;

    public Test(T value) {
        super();
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}
