package sprint2.BlackBook.Chap08_Localize.question4;

public class Main {
    public static void main(String[] args) {
        Item a = new Item.Builder()
                .setName("Sample")
                .build();
        System.out.println(a.getName());
    }
}
