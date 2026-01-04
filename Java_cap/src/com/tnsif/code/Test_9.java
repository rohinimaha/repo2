package com.tnsif.code;

class C3 {

    final void show() {
        System.out.println("C3 show");
    }
}

class D3 extends C3 {

    // ❌ Cannot override show() because it is final
    // void show() { }  // This would cause compilation error

    void display() {
        System.out.println("D3 display");
    }
}

public class Test_9 {

    public static void main(String[] args) {

        C3 obj = new D3();
        obj.show();   // Allowed
    }
}

