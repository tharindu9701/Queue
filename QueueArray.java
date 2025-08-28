public class QueueArray{
	String[] array;
	int front,rear,size,capacity;
	
	public QueueArray(int capacity){
		this.capacity = capacity;
		this.array = new String[capacity];
		this.front =0;
		this.rear = -1;
		this.size = 0;
		
	}
	
	public boolean isEmpty(){
		return rear < front;
	}
	public boolean isFull(){
		return rear == capacity-1;
	}
	public int getSize(){
		return size;
	}
	public void Enqueue(String value){
		if(isFull()){
			System.out.println("Queue is Full");
		}
		else {
			array[++rear] =value;
			size++;
		}
	}
	
	/*public String dequeue(){
		if (isEmpty()){
			return "Queue is empty.";
			
		}
		else 
		{
			String value = array[front];
			front = front + 1;
			size--;
			return value;
		}
	}*/
	
	/*public void dequeue(){
		if (isEmpty()){
			System.out.println("Queue is empty");
		}
		else {
			array[front++] = "";
		}
	}*/
	
	public void dequeue(){
		if (isEmpty()){
			System.out.println("Queue underflow");
		}
		else{
			for(int i=0; i < rear ; i++){
				array[i] = array[i+1];
			}
		rear--;	
		}
	}
	/*public void display(){
		for(int i = front; i<= rear; i++){
			if(i==front){
				System.out.print("Queue is : [" + array[i]);
			}
			else if(i == rear){
				System.out.print("," +array[i]+ " ]\n");
			}
			else {
				System.out.print(","+array[i]);
			}
		}
	}*/
	
	public void display(){
		System.out.print("Queue : ");
		if(isEmpty()){
			System.out.println("Queue is empty");
		}
		else{
			for(int i = front; i<=rear; i++){
				System.out.print(array[i]+" ");
			}
		}
		System.out.println();	
	}
	
	public static void main(String[] args){
		QueueArray arr = new QueueArray(5);
		
		arr.Enqueue("ab");
		arr.Enqueue("cd");
		arr.Enqueue("ef");
		arr.Enqueue("gh");
		
		arr.display();
		arr.dequeue();
		arr.display();
		arr.dequeue();
		arr.display();
		arr.dequeue();
		arr.display();
		arr.dequeue();
		arr.display();
		
		
	}

}