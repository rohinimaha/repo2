package com.tnsif.code;

class Person {
}

class Student extends Person {
}

public class Test_6 {

    public static void main(String[] args) {

        Person p = new Student();   // Upcasting
        System.out.println(p);
    }
}

