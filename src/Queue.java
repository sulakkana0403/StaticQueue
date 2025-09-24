public class Queue {
    int front;
    int rear;
    int capacity;
    int size;
    int[] array;
    public Queue(int capacity)
    {
        this.capacity = capacity;
        array = new int[capacity];
        front = 0;
        rear = 0;
        size = 0;
    }

    public boolean isFull(){
        return size == capacity;
    }
    public boolean isEmpty(){
        return size == 0;
    }

    public void enqueue(int data)
    {
        if (isFull())
        {
            System.out.println("Queue is full");
            return;
        }
        array[rear % capacity] = data;
        rear++;
        size++;
        System.out.println("Inserted: " + data);
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        int fData = array[front % capacity];
        front++;
        size--;
        return fData;
    }

    public void printQueue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.print("Queue elements: ");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            System.out.print(array[index] + " ");
        }
        System.out.println();
    }

}

