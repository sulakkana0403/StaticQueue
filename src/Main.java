public class Main {
    public static void main(String[] args) {
        Queue q1=new Queue(4);
        q1.enqueue(10);
        q1.enqueue(20);
        q1.enqueue(30);
        q1.enqueue(40);
        q1.dequeue();
        q1.enqueue(50);

        q1.printQueue();

    }
}