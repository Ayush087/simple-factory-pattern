package org.ayush;

import org.ayush.emuns.ShapeType;
import org.ayush.entities.Shape;
import org.ayush.factory.ShapeFactory;

public class SimpleShapeFactoryShop {
    public static void main(String[] args) {
        Shape shape1 = ShapeFactory.createShape(ShapeType.CIRCLE);
        shape1.draw();
        shape1.computeArea();

        Shape shape2 = ShapeFactory.createShape(ShapeType.SQUARE);
        shape2.draw();

        Shape shape3 = ShapeFactory.createShape(ShapeType.RECTANGLE);
        shape3.draw();
    }
}