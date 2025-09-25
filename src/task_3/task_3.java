package task_3;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class task_3 {

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+<>?";
    private static final String ALL = UPPER + LOWER + DIGITS + SYMBOLS;
    private static final Random random = new Random();

    public static void main(String[] args) {
        int passwordLength = getPasswordLength();
        String password = generatePassword(passwordLength);
        System.out.println("Сгенерированный пароль: " + password);
    }

    public static int getPasswordLength() {
        boolean validGet = false;
        int passLength = 0;
        while (!validGet) {
            try {
                Scanner input = new Scanner(System.in);
                System.out.print("Введите длину генерируемого пароля (от 8 до 12 символов): ");
                passLength = input.nextInt();
                if (passLength < 8 || passLength > 12) {
                    System.out.println("Ошибка! Введите длину от 8 до 12 символов");
                    continue;
                }
                validGet = true;
            } catch (InputMismatchException e) {
                System.out.println("Ошибка! Введите число!");
            }
        }
        return passLength;
    }

    public static String generatePassword(int length) {
        StringBuilder password = new StringBuilder();

        // Гарантируем наличие всех типов символов
        password.append(getRandomChar(UPPER));
        password.append(getRandomChar(LOWER));
        password.append(getRandomChar(DIGITS));
        password.append(getRandomChar(SYMBOLS));

        // Остальные символы добавляем в случайные позиции
        for (int i = 4; i < length; i++) {
            int randomPosition = random.nextInt(password.length() + 1);
            char randomChar = getRandomChar(ALL);

            if (randomPosition == password.length()) {
                password.append(randomChar);
            } else {
                password.insert(randomPosition, randomChar);
            }
        }

        return password.toString();
    }

    private static char getRandomChar(String charSet) {
        int randomIndex = random.nextInt(charSet.length());
        return charSet.charAt(randomIndex);
    }
}