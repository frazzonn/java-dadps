import java.util.Stack;

public class MinMaxStack {

    private Stack<Integer> stack;
    private Stack<Integer> minStack;
    private Stack<Integer> maxStack;

    public MinMaxStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
        maxStack = new Stack<>();
    }


    public void push(int value) {

        stack.push(value);


        if (minStack.isEmpty() || value <= minStack.peek()) {
            minStack.push(value);
        }


        if (maxStack.isEmpty() || value >= maxStack.peek()) {
            maxStack.push(value);
        }
    }


    public int pop() {

        if (stack.isEmpty()) {
            throw new RuntimeException("Pilha vazia");
        }

        int removed = stack.pop();

        if (removed == minStack.peek()) {
            minStack.pop();
        }

        if (removed == maxStack.peek()) {
            maxStack.pop();
        }

        return removed;
    }


    public int top() {

        if (stack.isEmpty()) {
            throw new RuntimeException("Pilha vazia");
        }

        return stack.peek();
    }


    public int min() {

        if (minStack.isEmpty()) {
            throw new RuntimeException("Pilha vazia");
        }

        return minStack.peek();
    }


    public int max() {

        if (maxStack.isEmpty()) {
            throw new RuntimeException("Pilha vazia");
        }

        return maxStack.peek();
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }

    @Override
    public String toString() {
        return stack.toString();
    }
}
