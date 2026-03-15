import java.util.Scanner;

public class prac10 {

    static String[] users = new String[15];
    static String[] passwords = new String[15];
    static String[] bannedPasswords = {"admin", "pass", "password", "qwerty", "ytrewq"};
    static int bannedCount = 5;

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            try {
                System.out.println("\n1 - Додати користувача");
                System.out.println("2 - Видалити користувача");
                System.out.println("3 - Увійти");
                System.out.println("4 - Додати заборонений пароль");
                System.out.println("0 - Вихід");

                int choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 1) addUser();
                else if (choice == 2) deleteUser();
                else if (choice == 3) login();
                else if (choice == 4) addBannedPassword();
                else if (choice == 0) break;
                else throw new IllegalArgumentException("Невірний пункт меню");

            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    static void addUser() {

        System.out.print("Введіть ім'я: ");
        String name = scanner.nextLine();

        if (name.length() < 5) {
            throw new IllegalArgumentException("Ім'я повинно мати мінімум 5 символів");
        }

        if (name.contains(" ")) {
            throw new IllegalArgumentException("Ім'я не повинно містити пробіли");
        }

        System.out.print("Введіть пароль: ");
        String pass = scanner.nextLine();

        checkPassword(pass);

        for (int i = 0; i < users.length; i++) {
            if (users[i] == null) {
                users[i] = name;
                passwords[i] = pass;
                System.out.println("Користувача додано");
                return;
            }
        }

        throw new IllegalStateException("Більше 15 користувачів додати не можна");
    }

    static void deleteUser() {

        System.out.print("Введіть ім'я користувача: ");
        String name = scanner.nextLine();

        for (int i = 0; i < users.length; i++) {
            if (name.equals(users[i])) {
                users[i] = null;
                passwords[i] = null;
                System.out.println("Користувача видалено");
                return;
            }
        }

        throw new IllegalArgumentException("Користувача не знайдено");
    }

    static void login() {

        System.out.print("Ім'я: ");
        String name = scanner.nextLine();

        System.out.print("Пароль: ");
        String pass = scanner.nextLine();

        for (int i = 0; i < users.length; i++) {
            if (name.equals(users[i]) && pass.equals(passwords[i])) {
                System.out.println("Користувача успішно аутентифіковано");
                return;
            }
        }

        throw new IllegalArgumentException("Невірне ім'я або пароль");
    }

    static void addBannedPassword() {

        System.out.print("Введіть заборонений пароль: ");
        String pass = scanner.nextLine();

        if (bannedCount >= bannedPasswords.length) {

            String[] newArray = new String[bannedPasswords.length + 5];

            for (int i = 0; i < bannedPasswords.length; i++) {
                newArray[i] = bannedPasswords[i];
            }

            bannedPasswords = newArray;
        }

        bannedPasswords[bannedCount] = pass;
        bannedCount++;

        System.out.println("Пароль додано до заборонених");
    }

    static void checkPassword(String pass) {

        if (pass.length() < 10) {
            throw new IllegalArgumentException("Пароль повинен мати мінімум 10 символів");
        }

        if (pass.contains(" ")) {
            throw new IllegalArgumentException("Пароль не повинен містити пробіли");
        }

        int digits = 0;
        int special = 0;

        for (int i = 0; i < pass.length(); i++) {

            char c = pass.charAt(i);

            if (c >= '0' && c <= '9') digits++;

            if (!Character.isLetterOrDigit(c)) special++;
        }

        if (digits < 3) {
            throw new IllegalArgumentException("Пароль повинен містити мінімум 3 цифри");
        }

        if (special < 1) {
            throw new IllegalArgumentException("Пароль повинен містити хоча б 1 спеціальний символ");
        }

        for (int i = 0; i < bannedCount; i++) {
            if (pass.contains(bannedPasswords[i])) {
                throw new IllegalArgumentException("Пароль містить заборонене слово");
            }
        }
    }
}