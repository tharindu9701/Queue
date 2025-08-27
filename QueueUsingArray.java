public class QueueUsingArray {
    int[] array;
    int front,rear,size,capacity;

    public QueueUsingArray(int capacity){
        this.capacity = capacity;
        this.array = new int[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }
    public boolean isEmpty(){
        return size == 0;
    }

    public boolean isFull(){
        return size == capacity;
    }

    public int getSize(){
        return size;
    }
    public void enqueue(int value){
        if (isFull()){
            System.out.println("Queue is full");
        }
        else{
            rear = rear +1 ;
            array[rear] = value;
            size++;
        }
    }
    public int dequeue(){
        if (isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        } else {
            int value = array[front];
            front = (front + 1);
            size--;
            return value;
        }
    }
    public int peek(){
        if (isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        } else {
            return array[front];
        }
        
    }
    public void display(){
        if (isEmpty()){
            System.out.println("Queue is Empty");
        }
        else{
            System.out.println("Queue elements are : ");
            for (int i=front; i<= rear; i++){
                if( i == front){
                    System.out.print("[" +array[i]);
        
                }
                else if(i == rear){
                    System.out.print("," + array[i] + "]");
                }
                else {
                    System.out.print("," + array[i]);
                }
            }
        }
    }

public static void main(String[] args){
    QueueUsingArray queue = new QueueUsingArray(5);
    queue.enqueue(1);
    queue.enqueue(2);
    queue.enqueue(3);
    queue.display();
    System.out.println("\nDequeued: " + queue.dequeue());
    queue.display();
    System.out.println("\nFront element: " + queue.peek());
    System.out.println("\nQueue size: " + queue.getSize());
}

}
