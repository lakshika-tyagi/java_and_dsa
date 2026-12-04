public class QueueMain {
    static void main() throws Exception {
        DynamicQueue queue = new DynamicQueue(5);
        queue.insert(3);
        queue.insert(6);
        queue.insert(5);
        queue.insert(19);
        queue.insert(1);

        queue.display();

        System.out.println(queue.remove());
        System.out.println(queue.peek());

        queue.display();

        queue.remove();
        queue.remove();
        queue.remove();
        queue.display();
        queue.insert(23);
        queue.insert(3);
        queue.insert(34);
        queue.insert(35);
        queue.insert(36);
        queue.insert(37);
        queue.insert(38);
        queue.display();

    }
}
