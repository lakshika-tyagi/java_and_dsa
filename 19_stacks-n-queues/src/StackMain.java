public class StackMain {
    static void main() throws StackException {
        DynamicStack stack = new DynamicStack(5);
        stack.push(35);
        stack.push(42);
        stack.push(2);
        stack.push(9);
        stack.push(18);
        stack.push(89);

        System.out.println(stack.push(3));

        System.out.println(stack.pop());
        System.out.println(stack.peek());
        System.out.println(stack.size());


    }
}
