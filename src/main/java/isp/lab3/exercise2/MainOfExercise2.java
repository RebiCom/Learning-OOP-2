package isp.lab3.exercise2;


public class MainOfExercise2 {
    public static void main(String[] args)
    {
        Rectangle r = new Rectangle (5,3);
        int lungime = r.getLength();
        int latime = r.getWidth();
        String culoare = r.getColor();
        int perimetru = r.getPerimeter();
        int aria = r.getArea();

        System.out.println("--- Detalii Dreptunghi ---");
        System.out.println("Lungime: " + lungime);
        System.out.println("Latime: " + latime);
        System.out.println("Culoare: " + culoare);
        System.out.println("Perimetru: " + perimetru);
        System.out.println("Arie: " + aria);
    }
}
