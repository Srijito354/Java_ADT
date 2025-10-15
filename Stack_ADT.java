import java.io.*;

public class Stack_ADT{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // creating a stack object.
        Stack stack = new Stack(5); // setting maximum capacity of stack to 5 elements (since we are using an array).

        // getting choice from user (I thought of making it more interactive, sir. You can notice the same in all the programs in this zip file).
        System.out.println("Enter 1 to push, 2 to pop, 3 to peek, and 4 to end the program.");
        int choice;

        while(true){
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(br.readLine());
            if (choice == 1){
                System.out.print("You have chosen to push. Please input number you want to enter: ");
                int num = Integer.parseInt(br.readLine());
                stack.push(num);
            }
            
            else if (choice == 2){
                System.out.print("You have chosen to pop. Here's the popped element: ");
                System.out.println(stack.pop());
            }

            else if (choice == 3){
                System.out.print("You have chosen to peek. Here's the top-most element: ");
                System.out.println(stack.peek());
            }

            else if (choice == 4){
                System.out.println("Exiting system!");
                break;
            }
        }

    }
}

class Stack {
    int maxSize;
    int top;
    int[] stackArray; // declaring an integer array. (I'm yet to cover other forms of arrays in detail.)

    // creating a stack constructor.
    public Stack(int size) {
        maxSize = size;
        stackArray = new int[maxSize];
        top = -1; // since the stack is supposed to be empty at the very beginning.
    }

    // creating the push operation.
    public void push(int value) {
        if (top == maxSize-1){
            System.out.println("Stack overflow, you got here! Better check, before you push integers again...");
        }
        else{
            top += 1;
            stackArray[top] = value;
        }
    }

    // creating the pop operation.
    public int pop(){
        if(isEmpty()) {
            System.out.println("Oops! Stack underflow. Maybe, check before you pop, dude!");
        }
        top -= 1;
        return stackArray[top];
    }

    // creating the peek operation.
    public int peek() {
        if (isEmpty()){
            System.out.println("Stack's empty for you... Nvm, you can't peek!");
        }
        return stackArray[top];
    }

    // function (method) to check is stack is empty.
    public boolean isEmpty(){
        return (top == -1);
    }

    public int size() {
        return top + 1;
    }
}