import java.io.*;

public class Queque_ADT {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        Queque queque = new Queque(5);

        System.out.println("Enter 1 to enqueque, 2 to dequeque, and 3 to exit completely...");
        int choice;

        while(true){
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(br.readLine());
            if(choice == 1){
                System.out.print("You have chosen to enqueque. Please enter value: ");
                int num = Integer.parseInt(br.readLine());
                queque.enqueque(num);
            }
            else if(choice == 2){
                System.out.print("You have chosen to dequeque. Here is the dequequed element: ");
                System.out.println(queque.dequeque());
            }
            else if(choice == 3){
                System.out.print("Exiting system!");
                break;
            }
        }
    }
}

class Queque {
    int front = 0, rear;
    int maxSize;
    int[] quequeArray;

    public Queque(int size) { // creating a queque constructor.
        maxSize = size;
        quequeArray = new int[maxSize];
        rear = -1; // since the queque is supposed to empty at the very beginning.
    }

    public void enqueque(int value) {
        if (rear == maxSize - 1){
            System.out.println("The queque is already full. Better try, next time!");
        }
        else{
            rear += 1;
            quequeArray[rear] = value;
        }
    }

    public int dequeque() {
        if (isEmpty()) {
            System.out.println("Queque is currently empty. Please try after 1 or more than one enqueque operation!");
        }
        front += 1;
        return quequeArray[front];
    }

    public boolean isEmpty() {
        return (rear == -1);
    }
}