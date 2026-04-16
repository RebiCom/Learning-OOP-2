package isp.lab3.exercise4;

public class TestMyPoint {
    public static void main(String[] args) {
        // 3. Creare două puncte
        MyPoint p1 = new MyPoint(1, 2, 3);
        MyPoint p2 = new MyPoint(); // (0,0,0)
        p2.setXYZ(4, 5, 6);

        // Calcul și afișare distanță
        System.out.println("Punctul 1: " + p1.toString());
        System.out.println("Punctul 2: " + p2.toString());

        double d = p1.distance(p2);
        System.out.println("Distanța între puncte: " + d);
    }
}