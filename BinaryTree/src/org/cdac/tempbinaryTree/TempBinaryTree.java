package org.cdac.tempbinaryTree;

import java.util.Scanner;

import org.cdac.binaryTree.BinaryTree;
import java.util.Scanner;

class BTNode<T> {
    T data;
    BTNode<T> leftChild;
    BTNode<T> rightChild;

    public BTNode(T data) {
        this.data = data;
        this.leftChild = null;
        this.rightChild = null;
    }
}

public class TempBinaryTree<T> {
    private BTNode<T> root;
    private Scanner sc;

    public TempBinaryTree() {
        this.root = null;
        this.sc = new Scanner(System.in);
    }

    private int ask() {
        System.out.println("1.Left \n2.Right");
        int choice = sc.nextInt();
        return choice;
    }

    public void createTree(int n) {
        for (int i = 0; i < n; i++) {
            System.out.print("Enter node value: ");
            // Supposing T is Integer for input; adjust parsing for other types as needed
            T data = (T) sc.next(); // Unsafe, but allows generic demo (use Integer.valueOf if only supporting Integer)
            BTNode<T> node = new BTNode<>(data);

            if (root == null) {
                root = node;
            } else {
                BTNode<T> curr = root;
                while (true) {
                    int choice = ask();
                    if (choice == 1) {
                        if (curr.leftChild == null) {
                            curr.leftChild = node;
                            break;
                        } else {
                            curr = curr.leftChild;
                        }
                    } else if (choice == 2) {
                        if (curr.rightChild == null) {
                            curr.rightChild = node;
                            break;
                        } else {
                            curr = curr.rightChild;
                        }
                    } else {
                        System.out.println("Invalid choice, please enter 1 or 2.");
                    }
                }
            }
        }
    }

    // Example traversal: Inorder
    public void inorder() {
        inorderHelper(root);
        System.out.println();
    }

    private void inorderHelper(BTNode<T> node) {
        if (node == null) return;
        inorderHelper(node.leftChild);
        System.out.print(node.data + " ");
        inorderHelper(node.rightChild);
    }

    public static void main(String[] args) {
        TempBinaryTree<String> tree = new TempBinaryTree<>();
        Scanner inputScanner = new Scanner(System.in);
        System.out.print("Enter number of nodes: ");
        int n = inputScanner.nextInt();
        tree.createTree(n);
        System.out.print("Inorder traversal: ");
        tree.inorder();
    }
}

