package dev.breno.labs.week05;

import java.util.List;

public class AreaCalculator {


    public double totalArea(List<Shape> shapes) {
        double totalArea = 0;
        for(Shape shape: shapes) {

            totalArea += shape.getArea();
        }

        return totalArea;
    }
}
