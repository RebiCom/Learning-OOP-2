package isp.lab3.exercise1;

import org.junit.Test;
import org.junit.Assert;

public class TreeTest {
    @Test
    public void testFrow(){
        Tree tree = new Tree();
        tree.grow(-20);
        Assert.assertEquals("15", tree.toString());
        tree.grow(0);
        Assert.assertEquals("15", tree.toString());
        tree.grow(10);
        Assert.assertEquals("25", tree.toString());

    }
    @Test
    public void testToString(){
        Tree tree = new Tree();
        Assert.assertEquals("15", tree.toString());
    }
}
