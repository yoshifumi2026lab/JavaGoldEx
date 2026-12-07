package sprint2.BlackBook.Chap01_CollectionEX.question8;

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
