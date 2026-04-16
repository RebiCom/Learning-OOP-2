package isp.lab3.exercise4;

public class MainOfExercise4 {
    public static void main(String[] args) {
        // 3. Create two point objects
        MyPoint p1 = new MyPoint(1, 2, 3);
        MyPoint p2 = new MyPoint(4, 5, 6);

        // Calculate and display distance between them
        double d = p1.distance(p2);

        System.out.println("Punctul 1: " + p1);
        System.out.println("Punctul 2: " + p2);
        System.out.println("Distanța între ele: " + d);
    }
}