package dev.breno.labs.week05;

public class Rectangle implements Shape{
    private final double height;
    private final double width;

    public Rectangle(double height, double width){
        this.height = height;
        this.width = width;
    }

    @Override
    public double getArea() { return height * width;}
}
