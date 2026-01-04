package com.tnsif.code;

class E2 {

    private int x = 5;

    int getX() {          // getter to access private variable
        return x;
    }
}

class F2 extends E2 {

    int x = 15;

    void print() {
        System.out.println("Child x = " + x);
        System.out.println("Parent x = " + getX());
    }
}

public class Test_11 {

    public static void main(String[] args) {

        F2 obj = new F2();
        obj.print();
    }
}

