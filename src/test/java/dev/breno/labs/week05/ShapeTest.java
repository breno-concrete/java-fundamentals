package dev.breno.labs.week05;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ShapeTest {

    @Test
    void  circleAreaIsPiTimesRadiusSquared() {
        Shape shape = new Circle(2);
        assertEquals(Math.PI * 4, shape.getArea(), 0.0001);
    }

    @Test
    void rectangleAreaIsHeightTimesWidth() {
        Shape shape = new Rectangle(4, 3);
        assertEquals(12, shape.getArea(), 0.0001);
    }

    @Test
    void totalAreaSumsMixedShapes() {
        AreaCalculator areas = new AreaCalculator();
        double total = areas.totalArea(List.of(new Rectangle(4, 3), new Circle(2), new Rectangle(4, 4), new Square(6)));

        assertEquals(Math.PI * 4 + 12 + 16 + 36, total, 0.0001);
    }

    @Test
    void squareShapeIsSideTimesSide() {
        Shape shape = new Square(4);
        assertEquals(16, shape.getArea(), 0.0001);
    }

    @Test
    void overloadIsChosenByVariableType() {
        Shape s = new Circle(4);
        ShapeDescriber describer = new ShapeDescriber();
        assertEquals("shape",  describer.describe(s));
        assertEquals(Math.PI * 16, s.getArea(), 0.0001);
    }

}
