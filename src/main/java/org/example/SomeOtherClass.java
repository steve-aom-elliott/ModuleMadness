package org.example;

import org.example.existing.A;

public class SomeOtherClass {
    public void someOtherMethod() {
        A.getNumber();
        A temp = new A();
        temp.getString();
    }
}
