import java.util.*;

public class InBuiltExamples {
    static void main() {
        System.out.println("Stack");
        Stack<Integer> stack = new Stack<>();
        stack.push(35);
        stack.push(42);
        stack.push(2);
        stack.push(9);
        stack.push(18);
        System.out.println(stack);


        System.out.println(stack.peek());
        System.out.println(stack.pop());
        stack.push(50);
        System.out.println(stack.empty());

        System.out.println(stack.search(42));

        System.out.println("queue");
        Queue<Integer> queue = new LinkedList<>();
        queue.add(3);
        queue.add(6);
        queue.add(5);
        queue.add(19);
        queue.add(1);

        System.out.println(queue);
        System.out.println(queue.poll());
        System.out.println(queue.peek());
        System.out.println(queue.offer(3));
        System.out.println(queue.size());

        System.out.println("dequeue");
        Deque<Integer> deque = new ArrayDeque<>();
        deque.addFirst(3);
        deque.addLast(5);
        deque.add(2);
        System.out.println(deque);

        deque.offerFirst(4);
        deque.offerLast(1);

        System.out.println(deque);
        System.out.println(deque.pollFirst());
        System.out.println(deque.pollLast());
        System.out.println(deque.peekFirst());
        System.out.println(deque.peekLast());

    }
}
