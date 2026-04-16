package isp.lab3.exercise3;

public class TestVehicle {

    public static void main(String[] args) {
        // 2. Creăm două obiecte și testăm getter/setter
        Vehicle v1 = new Vehicle("Dacia", "Logan", 150, 'B');
        Vehicle v2 = new Vehicle("Toyota", "Corolla", 180, 'D');

        System.out.println("Model initial v1: " + v1.getModel());
        v1.setSpeed(160);
        System.out.println("Viteza noua v1: " + v1.getSpeed());

        // 3. Comparăm cele două obiecte (ar trebui să fie false)
        System.out.println("Sunt v1 și v2 egale? " + v1.equals(v2));

        // Creăm un al treilea obiect identic cu v1 pentru a testa equals (true)
        Vehicle v3 = new Vehicle("Dacia", "Logan", 160, 'B');
        System.out.println("Sunt v1 și v3 egale? " + v1.equals(v3));

        // 4. Testăm metoda statică pentru numărul de obiecte
        Vehicle.displayNumberOfVehicles();

        // 5. Testăm metoda toString()
        System.out.println("Detalii v1: " + v1.toString());
        System.out.println("Detalii v2: " + v2.toString());
    }
}