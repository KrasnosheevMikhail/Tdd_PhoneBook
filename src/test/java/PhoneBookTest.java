import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.netology.PhoneBook;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PhoneBookTest {

    String name1 = "Misha";
    String name2 = "Tolya";
    String name3 = "Petya";
    Integer number1 = 890512345;
    Integer number2 = 891012345;
    Integer number3 = 895012345;
    PhoneBook phoneBook = new PhoneBook();


    @Test
    public void test_Add() {

        Assertions.assertEquals(1, phoneBook.add(name1, number1));
        Assertions.assertEquals(2, phoneBook.add(name2, number2));
        Assertions.assertEquals(2, phoneBook.add(name1, number1));
        Assertions.assertEquals(3, phoneBook.add(name3, number3));
    }

    @Test
    public void test_findByNumber() {
        phoneBook.add(name1, number1);
        phoneBook.add(name2, number2);
        phoneBook.add(name3, number3);

        Assertions.assertEquals(name1, phoneBook.findByNumber(number1));
        Assertions.assertEquals(name2, phoneBook.findByNumber(number2));
        Assertions.assertEquals(name3, phoneBook.findByNumber(number3));
    }

    @Test
    public void test_findByName() {
        phoneBook.add(name1, number1);
        phoneBook.add(name2, number2);
        phoneBook.add(name3, number3);

        Assertions.assertEquals(number1, phoneBook.findByName(name1));
        Assertions.assertEquals(number2, phoneBook.findByName(name2));
        Assertions.assertEquals(null, phoneBook.findByName("Vasya"));

    }

    @Test
    public void test_printAllNames() {
        phoneBook.add(name1, number1);
        phoneBook.add(name2, number2);
        phoneBook.add(name3, number3);

        List<String> expected = new ArrayList<>(Arrays.asList("Misha", "Petya", "Tolya"));
        List<String> result = phoneBook.printAllNames();
        Assertions.assertEquals(expected, result);
    }


}
