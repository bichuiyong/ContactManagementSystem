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

            System.out.print("\nНекорректный ввод номера телефона! \nПопробуйте еще раз: ");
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

    private boolean checkDuplicateData(String data, String[] array) {
        for (String name : array) {
            if (name == null) {
                continue;

            } else if (name.equalsIgnoreCase(data)) {
                return true;
            }
        }

        return false;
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
            System.out.println("\nКнига контактов переполнена!\n");
            return;
        }

        System.out.print("\nВведите имя контакта: ");
        String name = readDataFromUser(scanner);

        if (checkDuplicateData(name, contactsName)) {
            System.out.println("\nКонтакт с таким именем уже существует! Контакт не сохранен...\n");
            return;
        }

        String phoneNumber = enterValidPhoneNumber(scanner);

        if (checkDuplicateData(phoneNumber, contactsNumber)) {
            System.out.println("\nКонтакт с таким номером телефона уже существует! Контакт не сохранен...\n");
            return;
        }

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
        System.out.print("\nВведите имя контакта: ");
        String searchName = readDataFromUser(scanner);

        int indexOfFoundName = searchingData(searchName, contactsName);

        if (indexOfFoundName == -1) {
            System.out.println("\nКонтакт удален...\n");
            return;
        }

        System.out.printf("\nНайден контакт: %s -- %s\n", contactsName[indexOfFoundName], contactsNumber[indexOfFoundName]);
    }

    private void deleteContactByName(Scanner scanner) {
        System.out.print("\nВведите имя контакта: ");
        String searchName = readDataFromUser(scanner);

        int indexOfFoundName = searchingData(searchName, contactsName);

        if (indexOfFoundName == -1) {
            System.out.println("\nКонтакт удален...\n");
            return;
        }

        for (int i = indexOfFoundName; i < contactsName.length; i++) {
            if (i == contactsName.length - 1) {

                contactsName[i] = null;
                contactsNumber[i] = null;
                System.out.println("\nКонтакт удален...\n");

                return;
            }

            contactsName[i] = contactsName[i+1];
            contactsNumber[i] = contactsNumber[i+1];
        }

        System.out.println("\nКонтакт удален...\n");
    }

    private int searchingData(String searchData, String[] array) {
        int indexOfFoundName = -1;

        for (int i = 0; i < array.length; i++) {
            if (array[i] == null) {
                continue;

            } else if (array[i].equalsIgnoreCase(searchData)) {
                indexOfFoundName = i;
                break;
            }
        }

        return indexOfFoundName;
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
                deleteContactByName(scanner);

            } else if (choice.equals("5")) {
                scanner.close();
                exit = true;

            } else {
                System.out.println("\nНекорректный ввод. Попробуйте снова.\n");

            }
        }
    }
}
