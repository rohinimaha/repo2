package com.tnsif.oops.abstraction;

public class Rectangle extends Shape {

    private float length, breadth;

    public Rectangle() {
        length = 4;
        breadth = 3;
    }

    public Rectangle(float l, float b) {
        length = l;
        breadth = b;
    }

    @Override
    void calArea() {
        area = length * breadth;
    }

    @Override
    void show() {
        System.out.println("Rectangle Area = " + area);
    }
}
