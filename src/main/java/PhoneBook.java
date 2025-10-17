import java.util.*;

public class PhoneBook {

    private HashMap<String, Set<Integer>> phoneBook = new HashMap<>(); //создаем единый HashMap с названием phoneBook с которым мы будем работать на всем классе

    public void add(int num, String name) {
        phoneBook.putIfAbsent(name, new HashSet<>());
        phoneBook.get(name).add(num);
    }

    public Set<Integer> find(String name) {
        System.out.println("все номера телефонов " + name + " = " + phoneBook.getOrDefault(name, new HashSet<>()));
        return phoneBook.getOrDefault(name, new HashSet<>());
    }

    public void containsPhoneNumber(int num) {
        if (phoneBook == null) {
            System.out.println("Телефонная книга не создана");
            return;
        }

        boolean numberPresent = false; //создаем булевой тип, показывающий то есть ли номер телефона в системе или нет

        for (String name : phoneBook.keySet()) {
            if (phoneBook.get(name).contains(num)) {
                System.out.println("Номер " + num + " принадлежит: " + name);
                numberPresent = true;
            }
        }

        if (numberPresent == false) {
            System.out.println("Данного номера телефона нет в системе");
        }
    }

    // Вывод всех контактов
    public void printAllContacts() {
        if (phoneBook == null || phoneBook.isEmpty()) {
            System.out.println("Телефонная книга пуста");
        } else {
            System.out.println("Все контакты в телефонной книге:");
            for (String name : phoneBook.keySet()) {
                Set<Integer> numbers = phoneBook.get(name);
                System.out.println(name + ": " + numbers);
            }
        }
    }

}