package isp.lab3.exercise2;


public class Rectangle {
    private int lenght = 2;
    private int width = 1;
    private String color = "red";

    //One overloaded constructor which sets the length and the width;
    public Rectangle(int lenght, int width) {
    this.lenght = lenght;
    this.width = width;
    }
    //One overloaded constructor which sets the length, the width and the colors;
    public Rectangle(int lenght, int width, String color) {
        this.lenght = lenght;
        this.width = width;
        this.color = color;
    }
    /*Five public methods: getLength(),
     getWidth(), getColor(), getPerimeter() and getArea().*/
    public int getLength()
    {
        return this.lenght;
    }
    public int getWidth()
    {
        return this.width;
    }
    public int getPerimeter()
    {
        return this.lenght*2 + this.width*2;
    }
    public int getArea()
    {
        return this.lenght* this.width;
    }
    public String getColor()
    {
        return this.color;
    }

}
