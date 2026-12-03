package practice_4.solvers;

public class ForTaskSolver {

    public static void main(String[] args) {
        //проверка таблицы умножения для числа
        // multiplyTable(5);

        //проверка суммы всех чисел до числа
        System.out.println(sumOfNumber(10));


        //проверка метода по определнию простого числа
        System.out.println(checkNumberIsSimple(7));
        System.out.println(checkNumberIsSimple(6));


        //проверка метода по распечатке всех простых чисел до 100
        printAllSimpleNumbersBefore100();
    }



    public static void multiplyTable(int number) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(
                    number + " x " + i + " = " + number * i);
        }
    }


    public static int sumOfNumber (int n) {
        int sum = 0;

        // шаг 1. sum = 0. i=1 --> sum=1
        // шаг 2. sum = 1, i=2 --> sum=3
        // шаг 3. sum =3. i=3 ---> sum=6

        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        return sum;
    }


    public static boolean checkNumberIsSimple(int number) {
        //простое число - делится на себя и на 1
        // 1 ... 7 % == 0
        // надо пройтись от 2 до числа number-1 и проверить есть ли хотя бы одно число при делении на которое мы получаем остаток 0 ?
        // Пример: 7.
        // 2,3,4,5,6 --> простое
        // Пример 6. 2 ---> не простое

        boolean isSimple = true;

        for (int i = 2; i <= number-1; i++) {
            if (number % i == 0) {
                isSimple = false;
                break;
            }
        }
        return isSimple;

    }

    //отдельный метод для оригинальной задачи
    public static void printAllSimpleNumbersBefore100() {
        for (int i = 2; i <= 100; i++) {
            if (checkNumberIsSimple(i)) {
                System.out.println(i);
            }
        }
    }

}
