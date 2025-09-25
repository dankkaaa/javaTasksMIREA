package task_2;

import java.text.DecimalFormat;
import java.util.InputMismatchException;
import java.util.Scanner;

public class task_2 {

    // Курсы валют (константы)
    private static final double USD_RATE = 83.99; //доллары
    private static final double EUR_RATE = 98.6; // евро
    private static final double CNY_RATE = 11.72; // юани
    private static final double KZT_RATE = 6.49; //тенге
    private static final double AMD_RATE = 4.56; // армянские драмы

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double amountToConvert = 0;
        int choice = -1;
        boolean validAmount = false;
        while (!validAmount) {
            try {
                System.out.print("Введите сумму для перевода: ");
                amountToConvert = scanner.nextDouble();

                // Проверяем, что сумма положительная
                if (amountToConvert <= 0) {
                    System.out.println("Ошибка! Сумма должна быть положительной.\n");
                    continue; // Переходим к следующей итерации цикла
                }

                validAmount = true; // Ввод корректен, выходим из цикла
            } catch (InputMismatchException e) {
                System.out.println("Ошибка! Введите число, а не текст.\n");
                scanner.next(); // Очищаем некорректный ввод из сканера
            }
        }
        boolean validChoise = false;
        while (!validChoise) {
            try {
                System.out.println("""
                        -------------------------
                        -----------МЕНЮ----------
                        Выберите вашу валюту:
                        0 - доллар\
                        \s
                        1 - евро\
                        \s
                        2 - тенге\
                        \s
                        3 - драмы\
                        \s
                        4 - рубль\
                        \s
                        -------------------------""");
                choice = scanner.nextInt();

                if (choice < 0 || choice > 5) {
                    System.out.println("Введите числа от 0 до 5");
                    continue;
                }
                validChoise = true;
            } catch (InputMismatchException e) {
                System.out.println("Ошибка! Введён текст, а не число!");
                scanner.next();
            }
            switch (choice) {
                case 0:
                    convertFromCurrency(amountToConvert, "доллары", USD_RATE);
                    break;
                case 1:
                    convertFromCurrency(amountToConvert, "евро", EUR_RATE);
                    break;
                case 2:
                    convertFromCurrency(amountToConvert, "тенге", KZT_RATE);
                    break;
                case 3:
                    convertFromCurrency(amountToConvert, "драмы", AMD_RATE);
                    break;
                case 4:
                    convertFromCurrency(amountToConvert, "рубли", 1.0);
                    break;
                default:
                    System.out.println("Ошибка! Выбран несуществующий пункт меню.\n");
            }
        }
        scanner.close();
    }
    private static void convertFromCurrency(double amount, String currencyName, double rateToRuble) {
        System.out.println("Вы выбрали " + currencyName + "!");

        // Конвертируем сначала в рубли (общий знаменатель)
        double amountInRubles = amount * rateToRuble;

        // Конвертируем из рублей во все остальные валюты
        double amountInUsd = amountInRubles / USD_RATE;
        double amountInEur = amountInRubles / EUR_RATE;
        double amountInCny = amountInRubles / CNY_RATE;
        double amountInKzt = amountInRubles / KZT_RATE;
        double amountInAmd = amountInRubles / AMD_RATE;

        // Создаем форматтер для округления до двух знаков
        DecimalFormat df = new DecimalFormat("#.##");

        // Форматируем и выводим результат
        System.out.println("По курсу " + amount + " " + currencyName + " равняется:");
        System.out.println(df.format(amountInCny) + " CNY");
        System.out.println(df.format(amountInUsd) + " USD");
        System.out.println(df.format(amountInEur) + " EUR");
        System.out.println(df.format(amountInAmd) + " AMD");
        System.out.println(df.format(amountInKzt) + " KZT");
        System.out.println(df.format(amountInRubles) + " RUB\n");
    }
}