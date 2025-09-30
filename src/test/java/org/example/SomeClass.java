package org.example;

import org.example.existing.A;
import org.example.existing.B;

public class SomeClass {
    public void someMethod() {
        A.getNumberA();
        A tempA = new A();
        tempA.getStringA();
    }

    public void someMethod2() {
        B.getNumberB();
        B tempB = new B();
        tempB.getStringB();
    }
}
