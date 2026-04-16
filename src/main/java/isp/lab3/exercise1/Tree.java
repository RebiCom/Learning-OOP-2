package isp.lab3.exercise1;

public class Tree {
    private int height;
    public Tree()
    {
        this.height = 15;
    }
    public void grow(long meters){
        if(meters >= 1)
            this.height += meters;
    }
    public String toString(){
        return height + "";
    }
}
