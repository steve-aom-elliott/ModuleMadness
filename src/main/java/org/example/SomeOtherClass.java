package org.example;

import org.example.existing.A;

public class SomeOtherClass {
    public void someOtherMethod() {
        A.getNumberA();
        A temp = new A();
        temp.getStringA();
    }
}
