package org.ayush.entities;

public class Circle implements Shape {
    @Override
    public void computeArea() {
        System.out.println("Computing area for Circle...");
    }

    @Override
    public void draw() {
        System.out.println("Drawing circle...");
    }
}
