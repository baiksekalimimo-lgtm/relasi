package prosesor;

public class Main {

    public static void main(String[] argv) {
        Prosesor p = new Prosesor("Intel P4", 3, 1.8);
        Laptop l = new Laptop("Toshiba", p);
        l.tampilData();
        //contoh lain membuat objek
        Laptop l1 = new Laptop("HP", new Prosesor("AMD TURION", 2.2, 1.6));
        l1.tampilData();
    }

}
