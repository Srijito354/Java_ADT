// I will be honest. I took Gemini's help in this Linkedlist and the following Binary Search Tree implementation. Didn't quite know how to implement a LinkedList in Java.

import java.io.*;

public class LinkedList_ADT{

    Node head;

    public LinkedList_ADT(){
        this.head = null; // The list is empty initially.
    }

    // creating a method to add a new element at the end of the list.
    public void add(int data){
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode; // If list is empty. New node becomes the new head.
        }
        else {
            Node current = head;
            while (current.next != null){
                current = current.next;
            }
            current.next = newNode;
        }
    }

    // creating a method to print the elements of the linked list.
    public void display() {
        Node current = head;
        if (head == null){
            System.out.println("Linkedlist is empty. Cannot print anything!");
            return;
        }
        else {
            System.out.println("Linked list: ");
            while (current != null){
                System.out.print(current.data + " ");
                current = current.next;
            }
            System.out.print("\n");
        }
    }

    // creating a method to a delete a particular element from the linked list.
    public void delete(int data) {
        if (head == null) {
            System.out.println("List is empty. Cannot delete anything.");
        }

        if (head.data = data){
            head = head.next; // We are updating the head, if value of the current head is supposed to deleted.
            return;
        }

        Node current = head;
        Node previous = null;

        while (current!=null && current.data!=data){
            previous = current;
            current = current.next;
        }

        if (current == null){
            Sysytem.out.println("Node with data " + data + " not found.");
        }
        else {
            previous.next = current.next;
        }
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // creating a linked list object.
        LinkedList_ADT list = new LinkedList_ADT();

        System.out.println("Enter 1 to push into list, 2 to display the elements in the list, 3 to delete a particular element from the list, and 4 to exit completely...");
        int choice;

        while(true){
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(br.readLine());
            if(choice == 1){
                System.out.print("You have chosen to push. Please enter value: ");
                int num = Integer.parseInt(br.readLine());
                list.add(num);
            }
            else if(choice == 2){
                System.out.print("You have chosen to display. Here are the elements that were in the linked list: ");
                list.display();
            }
            else if(choice == 3){
                System.out.print("Enter value you want to delete: ");
                int del_elem = Integer.parseInt(br.readLine());
                list.delete(del_elem);
            }
            else if(choice == 4){
                System.out.print("Exiting system!");
                break;
            }
        }
}

class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null; // since, no next node, initially.
    }
}