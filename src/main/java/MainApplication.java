public class MainApplication {
    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();

        // Добавляем несколько номеров для одного человека
        phoneBook.add(691905, "Ясмин Башикова");
        phoneBook.add(617895, "Ясмин Башикова"); // второй номер
        phoneBook.add(596764, "Ясмин Башикова"); // третий номер

 //         Добавляем однофамильца
        phoneBook.add(7525299, "Каспер Башикова");

  //        Поиск всех номеров Ясмин
        phoneBook.find("Ясмин Башикова");

  //        Проверка наличия номера
        phoneBook.containsPhoneNumber(596764);
        phoneBook.containsPhoneNumber(7525299);
        phoneBook.containsPhoneNumber(6767676);

  //      Выписываем все значения
        phoneBook.printAllContacts();
    }
}