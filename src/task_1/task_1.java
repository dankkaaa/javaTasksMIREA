package task_1;
import java.util.Scanner;

public class task_1 {
    public static void main(String[] args) {
        // Список слов для угадывания
        String[] words = {"кошка", "стакан", "улица", "машина", "облако", "гитара"};

        // Выбираем случайное слово
        String secretWord = words[(int)(Math.random() * words.length)];

        // Массив для отображения угаданных букв
        char[] displayWord = new char[secretWord.length()];
        for (int i = 0; i < secretWord.length(); i++) {
            displayWord[i] = '_';
        }

        int lives = 6; // Количество жизней
        Scanner scanner = new Scanner(System.in);

        System.out.println("Добро пожаловать в игру 'Виселица'!");
        System.out.println("Угадайте слово. У вас " + lives + " жизней.");

        // Основной игровой цикл
        while (lives > 0) {
            // Показываем текущее состояние слова
            System.out.print("Слово: ");
            for (char c : displayWord) {
                System.out.print(c + " ");
            }
            System.out.println("\nОсталось жизней: " + lives);
            System.out.print("Введите букву: ");

            // Читаем букву от пользователя
            char guess = scanner.next().toLowerCase().charAt(0);

            // Проверяем, есть ли такая буква в слове
            boolean found = false;
            for (int i = 0; i < secretWord.length(); i++) {
                if (secretWord.charAt(i) == guess) {
                    displayWord[i] = guess; // Открываем букву
                    found = true;
                }
            }

            // Если буква не найдена, отнимаем жизнь
            if (!found) {
                lives--;
                System.out.println("Буквы '" + guess + "' нет в слове!");
            }

            // Проверяем, угадано ли все слово
            boolean wordGuessed = true;
            for (char c : displayWord) {
                if (c == '_') {
                    wordGuessed = false;
                    break;
                }
            }

            if (wordGuessed) {
                System.out.println("Поздравляем! Вы угадали слово: " + secretWord);
                break;
            }
        }

        // Если жизни закончились
        if (lives == 0) {
            System.out.println("Игра окончена! Загаданное слово было: " + secretWord);
        }

        scanner.close();
    }
}