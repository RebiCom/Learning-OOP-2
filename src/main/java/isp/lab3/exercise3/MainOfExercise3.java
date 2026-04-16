
package isp.lab3.exercise3;

public class MainOfExercise3 {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("Dacia", "Logan", 150, 'B');
        Vehicle v2 = new Vehicle("Toyota", "Corolla", 180, 'D');

        // Pct. din exercitiu:
        v1.setSpeed(160);
        System.out.println("Egale? " + v1.equals(v2));
        Vehicle.displayNumberOfVehicles(); // Metoda statică
        System.out.println(v1.toString());
    }
}