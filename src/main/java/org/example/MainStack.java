package org.example;

import java.util.ArrayDeque;

public class MainStack {
    ArrayDeque<Element> stack = new ArrayDeque<>();

    public void throwIfEmpty() {
        if (stack.isEmpty()) {
            throw new IllegalStateException("Stack underflow");
        }
    }

    public void push(Element element) {
        stack.push(element);
    }

    public Element pop() {
        throwIfEmpty();
        return stack.pop();
    }

    public Element peek() {
        throwIfEmpty();
        return stack.peek();
    }

    public Boolean isEmpty() {
        return stack.isEmpty();
    }
}
