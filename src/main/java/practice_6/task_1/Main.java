package practice_6.task_1;

public class Main {
    public static void main(String[] args) {
        Transport car = new Car(); // SOLID - L принуип подстановки Барбары Лисков
        Transport ship = new Ship(); // чтоб этот принцип сработал надо чтоб структура была одинаковая. надо чтоб у наследника был такой же конструктор
        Transport plane = new Plane();

        Dispatcher dispatcher = new Dispatcher();
        dispatcher.control(car);
        dispatcher.printTransportDetails(car);

        dispatcher.control(ship);
        dispatcher.printTransportDetails(ship);

        dispatcher.control(plane);
        dispatcher.printTransportDetails(plane);
    }
}
