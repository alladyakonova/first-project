package practice_2;

import practice_3.Test1;

public class Main {
    public static void main(String[] args) {
        // проверка конструктора по умолчанию
        //Student - тип данных - класс.
        // если зажать ctrl и навести на Student - провалимся в этот класс
        Student petya = new Student(18, "Петя");

        petya.print();


// печатаем поле age и age из объекта петя
        // System.out.println("Возраст Пети: " + petya.age);
        // System.out.println("Имя Пети: " + petya.name);
        // видим 0 и null если они не заданы никак

        Student kolya = new Student(20, "Коля");

        kolya.print();

        //System.out.println("Возраст Коли: " + kolya.age);
        //System.out.println("Имя Коли: " + kolya.name);
        // если в классе студент указаны значения то у коли и пети одинаковые значения будут

        //petya.setName("Антон");
        //
        // можем напрямую значение проставить, а не использовать set
        petya.name = "Антон";
        petya.print();
        //System.out.println("Новое имя Пети: " + petya.name);

        //то же самое
        // но сеттеры предпочтительнее
        //kolya.setAge(21);
        kolya.age = 21;
        kolya.print();
        //System.out.println("Новый возвраст Коли: " + kolya.age);

        // дебаггинг или дебаг - останавливать программу в момент исполнения.
        // жмем на строку, красная точка - хотим чтоб программа остановилась в этот момент (точка ОСТАНОВА)
 // вместо run запускаем debug - программа остановится ПЕРЕД точкой останова
        // строчка подсвечивается - значит она не исполнилась
        // в консоли дебаг отображаются созданные переменные
        // step over - кнопка шаг вперед. то есть не пойти в глубину.
        // step into - провалиться в глубину. пойти выполнить строку.


        Test1 test1 = new Test1();



    }
}
