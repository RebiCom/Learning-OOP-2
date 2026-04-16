package isp.lab3.exercise4;

public class MyPoint {
    private int x, y, z;

    // Constructori
    public MyPoint() { this(0, 0, 0); }

    public MyPoint(int x, int y, int z) {
        this.x = x; this.y = y; this.z = z;
    }

    // Getters & Setters
    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }
    public int getZ() { return z; }
    public void setZ(int z) { this.z = z; }

    public void setXYZ(int x, int y, int z) {
        this.x = x; this.y = y; this.z = z;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ", " + z + ")";
    }

    // Calculez distanța fata de coordonatele primite
    public double distance(int x, int y, int z) {
        return Math.sqrt(Math.pow(this.x - x, 2) + Math.pow(this.y - y, 2) + Math.pow(this.z - z, 2));
    }

    // Overload: Calcul ---distanță față de alt obiect MyPoint
    public double distance(MyPoint another) {
        return distance(another.x, another.y, another.z);
    }
}