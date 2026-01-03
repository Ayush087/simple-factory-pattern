package org.ayush.entities;

public class Square implements Shape {
    @Override
    public void computeArea() {
        System.out.println("Computing area for Sqaure...");
    }

    @Override
    public void draw() {
        System.out.println("Drawing square...");
    }
}
