package practice_2;

public class Student {
    //поля
    int age;
    String name;

    // пишем конструктор - его пишут в созданном классе. конструктор по умолчанию перестает дейстсовать даже если он прописан
    Student(int someAge, String someName) {
        this.age = someAge;
        this.name = someName;
    }

    //геттеры
    //геттер для поля age
    int getAge() {
        return this.age;
    }

    //геттер для поля name
    String getName() {
        return this.name;
    }

    // сеттер для поля age
    void setAge(int newAge) {
        this.age = newAge;
    }

    // сеттер для поля name
    void setName(String newName) {
        this.name = newName;
    }

    //создаем новый метод внутри студента вместо того чтоб каждый раз принт писать
    void print() {
        System.out.println("Возраcт " + this.age + ", имя " + this.name);
    }
    // базовая вещь - вынести повторяющийся код в метод. в main повторялись print

}
