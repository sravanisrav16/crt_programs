package cse;

public class Queue {
	    private int[] arr;
	    private int front, rear, size, capacity;
	    public Queue(int capacity) {
	        this.capacity = capacity;
	        arr = new int[capacity];
	        front = 0;
	        size = 0;
	        rear = capacity - 1;
	    }
	    public boolean isFull() {
	        return size == capacity;
	    }
	    public boolean isEmpty() {
	        return size == 0;
	    }
	    public void enqueue(int item) {
	        if (isFull()) {
	            System.out.println("Queue is full");
	            return;
	        }
	        rear = (rear + 1) % capacity;
	        arr[rear] = item;
	        size++;
	        System.out.println(item + " enqueued to queue");
	    }
	    public int dequeue() {
	        if (isEmpty()) {
	            System.out.println("Queue is empty");
	            return -1;
	        }
	        int item = arr[front];
	        front = (front + 1) % capacity;
	        size--;
	        return item;
	    }
	    public  int peek() {
	        if (isEmpty()) {
	            System.out.println("Queue is empty");
	            return -1;
	        }
	        return arr[front];
	    }
	    public void display() {
	        if (isEmpty()) {
	            System.out.println("Queue is empty");
	            return;
	        }
	        System.out.print("Queue elements: ");
	        for (int i = 0; i < size; i++) {
	            System.out.print(arr[(front + i) % capacity] + " ");
	        }
	        System.out.println();
	    }
	    public static void main(String[] args) {
	        Queue queue = new Queue(5);
	        queue.enqueue(10);
	        queue.enqueue(20);
	        queue.enqueue(30);
	        queue.enqueue(40);
	        queue.display();
	        System.out.println("Dequeued: " + queue.dequeue());
	        System.out.println("Front item: " + queue.peek());

	        queue.display();
	    }
	}
/*10 enqueued to queue
20 enqueued to queue
30 enqueued to queue
40 enqueued to queue
Queue elements: 10 20 30 40 
Dequeued: 10
Front item: 20
Queue elements: 20 30 40 
*/
