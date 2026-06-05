import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Створення програми для телеканалу \"Кіно\"");
        int maxMovies = readInt(scanner, "Введіть кількість фільмів, які потрібно додати до програми: ");

        MovieProgram kinoChannel = new MovieProgram("Кіно", maxMovies);

        System.out.println("\nВведення даних про фільми:");
        for (int i = 0; i < maxMovies; i++) {
            System.out.println("\n--- Фільм #" + (i + 1) + " ---");
            String title = readString(scanner, "Назва фільму: ");
            String genre = readString(scanner, "Жанр: ");
            int duration = readInt(scanner, "Тривалість (у хвилинах): ");
            String directorsInput = readString(scanner, "Режисери (через кому): ");

            String[] directors = directorsInput.split("\\s*,\\s*");

            kinoChannel.addMovie(title, genre, duration, directors);
        }

        kinoChannel.displayProgram();

        System.out.println("\nДемонстрація пошуку (використання об'єктів зовнішнього та внутрішнього класів)");
        String searchGenre = readString(scanner, "Введіть жанр для пошуку фільмів: ");
        kinoChannel.searchByGenre(searchGenre);

        scanner.close();
    }

    private static String readString(Scanner scanner, String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Помилка: Поле не може бути порожнім. Спробуйте ще раз.");
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value > 0) {
                    return value;
                } else {
                    System.out.println("Помилка: Значення має бути більшим за нуль.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Помилка: Введено некоректне число. Спробуйте ще раз.");
            }
        }
    }
}