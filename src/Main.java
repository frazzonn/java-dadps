public class Main {

    public static void main(String[] args) {

        MinMaxStack stack = new MinMaxStack();

        System.out.println("=== INSERÇÕES ===");

        pushAndShow(stack, 10);
        pushAndShow(stack, 5);
        pushAndShow(stack, 20);
        pushAndShow(stack, 3);
        pushAndShow(stack, 20);
        pushAndShow(stack, 3);

        System.out.println("\n=== REMOÇÕES ===");

        popAndShow(stack);
        popAndShow(stack);
        popAndShow(stack);
        popAndShow(stack);
    }

    private static void pushAndShow(MinMaxStack stack, int value) {

        stack.push(value);

        System.out.println("Push: " + value);
        System.out.println("Pilha: " + stack);
        System.out.println("Min: " + stack.min());
        System.out.println("Max: " + stack.max());
        System.out.println("----------------------");
    }

    private static void popAndShow(MinMaxStack stack) {

        int removed = stack.pop();

        System.out.println("Pop: " + removed);
        System.out.println("Pilha: " + stack);

        if (!stack.isEmpty()) {
            System.out.println("Min: " + stack.min());
            System.out.println("Max: " + stack.max());
        } else {
            System.out.println("Pilha vazia");
        }

        System.out.println("----------------------");
    }
}