import java.util.Scanner;

public class ContactSystemManagement {
    private String[] contactsName = new String[100];
    private String[] contactsNumber = new String[100];

    public void start(Scanner scanner) {
        menu(scanner);
        System.out.println("\nЗавершение программы...");
        scanner.close();
    }

    private String readDataFromUser(Scanner scanner) {
        String data = scanner.nextLine().trim();

        return data;
    }


    private String enterValidPhoneNumber(Scanner scanner) {
        System.out.print("Введите номер телефона: ");
        String phoneNumber;

        while (true) {
            phoneNumber = scanner.nextLine();

            if (phoneNumber.matches("\\d+")) {
                break;
            }

            System.out.print("Некорректный ввод номера телефона! \nПопробуйте еще раз: ");
        }

        return phoneNumber;
    }

    private void saveNewContact(String name, String phoneNumber) {
        for (int i = 0; i < contactsName.length; i++) {

            if (contactsName[i] == null) {

                contactsName[i] = name;
                contactsNumber[i] = phoneNumber;

                break;
            }
        }
    }

    private boolean checkDuplicateData(String checkName) {
        for (String name : contactsName) {
            if (name == null) {
                continue;

            } else if (name.equalsIgnoreCase(checkName)) {
                return false;
            }
        }

        return true;
    }

    private boolean checkAvailableSpace() {
        if (contactsName[contactsName.length - 1] != null) {
            return false;

        } else {
            return true;
        }
    }

    private void addNewContact(Scanner scanner) {
        if (!checkAvailableSpace()) {
            System.out.println("Книга контактов переполнена!");
            return;
        }

        System.out.print("\nВведите имя контакта: ");
        String name = readDataFromUser(scanner);

        if (!checkDuplicateData(name)) {
            System.out.println("Контакт с таким именем уже существует!");
            return;
        }

        String phoneNumber = enterValidPhoneNumber(scanner);
        saveNewContact(name, phoneNumber);
        System.out.println("\nКонтакт успешно сохранен... \n");
    }

    private void showContacts() {
        System.out.println();

        for (int i = 0; i < contactsName.length; i++) {
            if (contactsName[i] == null) {
                break;

            } else {
                System.out.printf("%d) %s -- %s%n", i + 1, contactsName[i], contactsNumber[i]);
            }
        }

        System.out.println();
    }

    private void searchContactByName(Scanner scanner) {
        int indexOfFoundName = -1;

        System.out.print("\nВведите имя контакта: ");
        String searchName = readDataFromUser(scanner);

        for (int i = 0; i < contactsName.length; i++) {
            if (contactsName[i] == null) {
                continue;

            } else if (contactsName[i].equalsIgnoreCase(searchName)) {
                indexOfFoundName = i;
                break;
            }
        }

        if (indexOfFoundName == -1) {
            System.out.println("Контакт не найден...");

        } else {
            System.out.printf("Найден контакт: %s -- %s%n", contactsName[indexOfFoundName], contactsNumber[indexOfFoundName]);
        }
    }

    private void deleteContactByName() {

    }

    public void menu(Scanner scanner) {
        boolean exit = false;

        while (!exit) {
            System.out.println("============= Menu =============");
            System.out.println("1. Добавить контакт");
            System.out.println("2. Показать список контактов");
            System.out.println("3. Поиск контакта по имени");
            System.out.println("4. Удаление контакта по имени");
            System.out.println("5. Выйти");
            System.out.print("Ввод: ");

            String choice = readDataFromUser(scanner);

            if (choice.equals("1")) {
                addNewContact(scanner);

            } else if (choice.equals("2")) {
                showContacts();

            } else if (choice.equals("3")) {
                searchContactByName(scanner);

            } else if (choice.equals("4")) {
                deleteContactByName();

            } else if (choice.equals("5")) {
                exit = true;

            } else {
                System.out.println("\nНекорректный ввод. Попробуйте снова.\n");

            }
        }
    }


}
