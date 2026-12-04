//class CustomQueue_2 {
//
//    protected int[] data;
//    private static final int DEFAULT_SIZE = 10;
//
//    int rear = -1;
//    int front = -1;
//
//    public CustomQueue_2() {
//        this(DEFAULT_SIZE);
//    }
//
//    public CustomQueue_2(int size) {
//        int[] data = new int[size];
//    }
//
//    public boolean push(int item){
//        if(isFull()){
//            System.out.println("queue is full");
//            return false;
//        }
//        if(front == -1)front = 1;
//        rear++;
//        data[rear] = item;
//        return true;
//    }
//
//    private boolean isFull() {
//        return rear == data.length-1;
//    }
//    private boolean isEmpty(){
//        return front == -1;
//    }
//
//    public int poll() throws Exception{
//        if(isEmpty()){
//            throw new Exception("queue is empty");
//        }
//        if(rear == 0)front = -1;
//        return data[rear--];
//    }
//
//    public int peek() throws Exception{
//        if(isEmpty()){
//            throw new Exception("queue is empty");
//        }
//        return data[rear];
//    }
//
//    public int size(){
//        return rear+1;
//    }
//
//}

public class CustomQueue {
    protected int[] data;
    private static final int DEFAULT_SIZE = 10;

    int end = 0;

    public CustomQueue() {
        this(DEFAULT_SIZE);
    }

    public CustomQueue(int size) {
        this.data = new int[size];
    }

    public boolean insert(int item){
        if(isFull()){
            System.out.println("queue is full !");
            return false;
        }
        data[end++] = item;
        return true;
    }

    private boolean isFull() {
        return end == data.length;
    }
    private boolean isEmpty() {
        return end == 0;
    }


    public int remove() throws Exception {
        if(isEmpty()){
            throw new Exception("queue is empty !");
        }
        int removed = data[0];
//        need to shift the elements to left
        for(int i = 1; i < end; i++){
            data[i-1] = data[i];
        }
        end--;

        return removed;

    }

    public int peek() throws Exception {
        if(isEmpty()){
            throw new Exception("queue is empty !");
        }
        return data[0];
    }

    public void display(){
        for(int i = 0; i < end; i++){
            System.out.print(data[i] + " <- ");
        }
        System.out.println("END");
    }
}
