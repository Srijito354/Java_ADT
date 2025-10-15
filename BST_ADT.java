import java.io.*;

public class BST_ADT {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader();
        BinarySearchTree bst = new BinarySearchTree();

        // Insert elements into the tree
        bst.insert(50);
        bst.insert(30);
        bst.insert(20);
        bst.insert(40);
        bst.insert(70);
        bst.insert(60);
        bst.insert(80);

        System.out.println("In-order traversal of the BST:");
        bst.inorder();  // Should print values in ascending order: 20 30 40 50 60 70 80

        // Search for a value
        System.out.println("\nSearch for 40: " + bst.search(40));  // true
        System.out.println("Search for 25: " + bst.search(25));  // false
    }
}


class BinarySearchTree {
    Node root;

    public BinarySearchTree() {
        root = null;
    }

    // Insert a new node with a given value
    public void insert(int data) {
        root = insertRec(root, data);
    }

    // Recursive function to insert a new value
    private Node insertRec(Node root, int data) {
        if (root == null) {
            root = new Node(data);
            return root;
        }

        if (data < root.data) {
            root.left = insertRec(root.left, data);
        } else if (data > root.data) {
            root.right = insertRec(root.right, data);
        }

        return root;
    }

    // Search for a node in the tree
    public boolean search(int data) {
        return searchRec(root, data);
    }

    // Recursive function to search for a value
    private boolean searchRec(Node root, int data) {
        if (root == null) {
            return false;
        }

        if (data < root.data) {
            return searchRec(root.left, data);
        } else if (data > root.data) {
            return searchRec(root.right, data);
        }

        return true; // data == root.data
    }

    // In-order traversal (left, root, right)
    public void inorder() {
        inorderRec(root);
    }

    // Recursive in-order traversal
    private void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.data + " ");
            inorderRec(root.right);
        }
    }
}