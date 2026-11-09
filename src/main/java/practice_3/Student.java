package practice_3;

import java.io.PrintStream;

public class Student {
    // static int maxYears;
    final static int MAX_YEARS = 11; //это необязательно но это договореннсоть
    static  int studentCount;

    // статические блоки кода

    static {
        MAX_YEARS = 12; // нельзя поменять значение финальной переменной
        // maxYears = 11;
        studentCount = 0;
    }



    private int age;
    String name;


    Student (int someAge, String someName) {
        this.age = someAge;
        this.name = someName;
        studentCount++; // инкремент - увеличение значения на 1

    }


    int getAge () {
        return this.age;
    }


    static void printMaxYears () {
        //static  int a = 0; - можно переменные внутри создать
        // System.out.println(maxYears);
        System.out.println(MAX_YEARS);
    }




}
