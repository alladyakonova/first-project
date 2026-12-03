package practice_1;

public class HelloWorld { // объявление класса
//поля
    static int a = 1;


//методы
//зеленая стрелочка - программа запускаема
// метод mail -   точка входа в программу
//для правил написания лучше ставить пробелы между числами и знаками - см сумму
    public static void main (String[] args) { //сигнатура метода main или объявление метода main
       int sum1; //объявление переменной - объявление типа и имени
        // инициализация - первое присваивание значения
      sum1 = sum(1000, 2000);
      // присвоим новое значение переменной или обновим значение переменной
        sum1 = 4;


       System.out.println("Результат сложения " + sum1);

       int mult1 = multiplay(3, 2);
       System.out.println("Результат умножения " + mult1);

       int subs1 = substract(10,3);
       System.out.println("Результат вычитания " + subs1);

        double div1 = divide(3,2);
        System.out.println("Результат деления " + div1);
    }

    public static int sum (int x, int y) {
        //тело метода
        return x + y;  //возвращаемое значение из метода
    }
    // если хочу чтоб метод был привязан к классу а не к объетку, указываем static
    public static int multiplay (int p, int k){  //аргументы метода
    int mult = p * k; //создала переменную, присвоила значение, равное результату умножения p и k
    return mult;
    }

    public static int substract(int g, int l) {
        return g - l;
    }
    public static double divide (int s, int h){
        return (double) s / h;
    }
}
