package week09_sakila_db;

import net.datafaker.Faker;

public class FakerExample {
    public static void main(String[] args) {
        Faker faker = new Faker();

        try {
            System.out.println(faker.name().firstName());
            System.out.println(faker.name().lastName());

            System.out.println(faker.address().streetAddress());
            System.out.println(faker.business().creditCardNumber());
            System.out.println(faker.finance().iban());
            System.out.println(faker.beer().brand());
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
