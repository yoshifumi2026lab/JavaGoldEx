package sprint2.BlackBook.Chap01_CollectionEX.question4;

public class Item<T> {
    private T value;

    public Item() {

    }

    public Item(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

}
