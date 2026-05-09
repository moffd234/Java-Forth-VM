package org.example;

import java.util.ArrayDeque;

public class MainStack {
    ArrayDeque<Element> stack = new ArrayDeque<>();

    public void isEmpty() {
        if (stack.isEmpty()) {
            throw new IllegalStateException("Stack underflow");
        }
    }
}
