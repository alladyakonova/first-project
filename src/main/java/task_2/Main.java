package task_2;

public class Main {
    public static void main(String[] args) {
        Item muq = new Item ("Кружка", 100, 2);
        Item microphone = new Electronics("Микрофон", 10000, 1);
        Item dress = new Clothes("Платье", 5000, 3);

        Manager kostya = new Manager();

        kostya.manage(muq);
        kostya.manage(microphone);
        kostya.manage(dress);

    }
}
