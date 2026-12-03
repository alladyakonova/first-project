package practice_4.solvers;

import java.util.Scanner;

public class WhileTaskSolver {

    public static void main(String[] args) {
        //проверка метода по распечатке всех чисел от 1 до 10
       // printAllNumberBefore10();

        //проверка программы по считыванию комманд пока не введут exit
        //commandReader();

        //проверка метода по подсчету сумм цифр в числе
        System.out.println(sumOfDigits(1101));


    }


    public static void printAllNumberBefore10() {
        int i = 1;
        while (i <= 10) {
            System.out.println(i);
            i++;
        }
    }

    public static void commandReader () {
        Scanner scanner = new Scanner(System.in);
        String command = "";
        //две строчки всегда сравниваются через equals, а не ==
        while (!command.equals("exit")) {
            System.out.println("Введите команду: ");
            command = scanner.nextLine();
        }
        System.out.println("Программа завершена");

    }

    public static  int sumOfDigits (int number) {
        // 123 - сумма цифр равна 6
        // остаток от деления на 10 - 123 % 10 = 3
        // 123 / 10 = 12. 12 %10 = 2.
        // 12 / 10 = 1.
        // 1 % 10 = 1.

        int sum = 0;
        while (number > 0) {
            sum = sum + number % 10;
            number = number / 10;
        }
        return sum;
    }

}
