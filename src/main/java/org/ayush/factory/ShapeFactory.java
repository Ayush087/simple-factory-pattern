package org.ayush.factory;

import org.ayush.emuns.ShapeType;
import org.ayush.entities.Circle;
import org.ayush.entities.Shape;
import org.ayush.entities.Square;
import org.ayush.exceptions.InvalidShapeException;

public class ShapeFactory {
    private ShapeFactory() {
    }

    public static Shape createShape(ShapeType shapeType) {
        Shape shape;
        switch (shapeType) {
            case ShapeType.CIRCLE -> shape = new Circle();
            case ShapeType.SQUARE -> shape = new Square();
            default -> throw new InvalidShapeException(shapeType + " Shape is not handled...");
        }
        return shape;
    }
}
