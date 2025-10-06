import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.netology.PhoneBook;

public class PhoneBookTest {

    String name1 = "Misha";
    String name2 = "Tolya";
    String name3 = "Petya";
    int number1 = 890512345;
    int number2 = 891012345;
    int number3 = 895012345;
    PhoneBook phoneBook = new PhoneBook();

    @Test
    public void test_Add() {

        Assertions.assertEquals(phoneBook.add(name1, number1), 1);
        Assertions.assertEquals(phoneBook.add(name2, number2), 2);
        Assertions.assertEquals(phoneBook.add(name1, number1), 2);
        Assertions.assertEquals(phoneBook.add(name3, number3), 3);
    }
}
