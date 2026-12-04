public class CircularQueue {

    protected int[] data;
    protected final static int DEFAULT_SIZE = 10;

    protected int front = 0;
    protected int end = 0;
    protected int size = 0;

    public CircularQueue() {
        this(DEFAULT_SIZE);
    }

    public CircularQueue(int size) {
        this.data = new int[size];
    }

    public boolean isFull(){
        return size == data.length; //ptr is at last index
    }
    public boolean isEmpty(){
        return size == 0;
    }

    public boolean insert(int item){
        if(isFull()) {
            System.out.println("queue is full!");
            return false;
        }
        data[end] = item;
        end = (end+1)% data.length;
        size++;
        return true;
    }

    public int remove() throws Exception {
        if(isEmpty()){
            throw new Exception("queue is empty");
        }
        int removed = data[front];
        front = (front+1)% data.length;
        size--;
        return removed;
    }


    public int peek() throws Exception {
        if(isEmpty()){
            throw new Exception("queue is empty");
        }
        return data[front];
    }

    public void display(){
        if(isEmpty()){
            System.out.println("queue is empty");
            return;
        }
        int i = front;
        do{
            System.out.print(data[i] + " <- ");
            i = (i+1)% data.length;
        }while(i != end);
        System.out.println("END");
    }
}
