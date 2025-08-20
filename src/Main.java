import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Объявить переменную с типом данных String, название которой состоит из нескольких слов, не инициализировать ей значение.
        String myStringVariable;

        // 2. Создать константу “NUM” с типом данных int и задать ей любое значение.
        final int NUM = 5; // Пример значения

        // 3. Создать переменную “word” с типом данных String и задать ей любое значение.
        String word = "пример";

        // 4. Задать значение переменной объявленной в пункте 1, которое состояло бы из результата конкатенации константы “NUM” и переменной “word”.
        myStringVariable = NUM + " " + word;

        // 5. Распечатать в консоли значение всех переменных.
        System.out.println("myStringVariable: " + myStringVariable);
        System.out.println("NUM: " + NUM);
        System.out.println("word: " + word);

        // 6. Условная конструкция для проверки значения NUM
        if (NUM < 0) {
            System.out.println("Вы сохранили отрицательное число");
        } else if (NUM > 0) {
            System.out.println("Вы сохранили положительное число");
        } else {
            System.out.println("Вы сохранили ноль");
        }

        // 7. Вывод строки “Введите ваше имя: ”
        System.out.print("Введите ваше имя: ");

        // 8. Считывание имени пользователя
        Scanner scanner = new Scanner(System.in);
        String userName = scanner.nextLine();

        // 9. Приветствие пользователя
        System.out.println("Привет, " + userName + "!");

        scanner.close(); // Закрываем сканер
    }
}
