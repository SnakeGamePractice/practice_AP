import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class prac {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            int menu = 0;

            while (menu != 3) {

                System.out.println("----- Меню -----");
                System.out.println("1 - Записати в файл");
                System.out.println("2 - Прочитати файл");
                System.out.println("3 - Вийти");
                System.out.print("Виберіть пункт: ");

                menu = input.nextInt();
                input.nextLine();

                if (menu == 1) {
                    writeFile();
                }

                if (menu == 2) {
                    readFile();
                }

                if (menu == 3) {
                    System.out.println("Програма завершена");
                }

            }
        }

    }

    public static void writeFile() {

        try {

            Scanner input = new Scanner(System.in);

            System.out.print("Введіть рядок: ");
            String text = input.nextLine();

            FileWriter writer = new FileWriter("file.txt", true);
            writer.write(text + "\n");
            writer.close();

            System.out.println("Рядок записаний");

        } catch (Exception e) {

            System.out.println("Помилка запису");

        }

    }

    public static void readFile() {

        try {

            File file = new File("file.txt");

            Scanner reader = new Scanner(file);

            System.out.println("Вміст файлу:");

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                System.out.println(line);

            }

            reader.close();

        } catch (Exception e) {

            System.out.println("Помилка читання файлу");

        }

    }

}