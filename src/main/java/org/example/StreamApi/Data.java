package org.example.StreamApi;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
@Getter
public class Data {
    private static List<Person> persons = new ArrayList<>();

    static {
        Person person1 = new Person("Игорь", "Иванов", 14);
        Person person2 = new Person("Игорь", "Петров", 15);
        Person person3 = new Person("Игорь", "Порошенко", 13);
        Person person4 = new Person("Петя", "Пузико", 21);

        persons.add(person1);
        persons.add(person2);
        persons.add(person3);
        persons.add(person4);
    }
    public static List<Person> getPersons(){
        return persons;
    }


}
