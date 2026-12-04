package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question15;

import java.util.function.Predicate;

import sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question15.Person.Gender;

public class NewSample {
    public static void main(String[] args) {
        Predicate<Person> isMale = p -> p.getGender().equals(Gender.MALE);

        Predicate<Person> isFemale = p -> p.getGender().equals(Gender.FEMALE);

        Predicate<Person> isAdult = p -> p.getAge() >= 20;

        Predicate<Person> criteria = isMale.or(isFemale.and(isAdult));

        Person sample = new Person(Gender.MALE, 19);
        if (criteria.test(sample)) {
            System.out.println("OK");
            return;
        }
        System.out.println("NG");
    }
}
