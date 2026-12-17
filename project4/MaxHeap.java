/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project4;

import java.lang.Comparable;
import java.security.Key;

/**
 * Max-heap implementation
 */
public class MaxHeap<E extends Comparable<? super E>> {

    private E[] Heap; // Pointer to the heap array
    private int size; // Maximum size of the heap
    private int n; // Number of things in heap

    /**
     * Constructor supporting preloading of heap contents
     */
    public MaxHeap(E[] h, int num, int max) {
        Heap = h;
        n = num;
        size = max;
        buildHeap();
    }

    /**
     * @return Current size of the heap
     */
    public int heapSize() {
        return n;
    }

    /**
     * @return True if pos a leaf position, false otherwise
     */
    public boolean isLeaf(int pos) {
        return (pos >= n / 2) && (pos < n);
    }

    /**
     * @return Position for left child of pos
     */
    public int leftChild(int pos) {
        assert pos < n / 2 : "Position has no left child";
        return 2 * pos + 1;
    }

    /**
     * @return Position for right child of pos
     */
    public int rightChild(int pos) {
        assert pos < (n - 1) / 2 : "Position has no right child";
        return 2 * pos + 2;
    }

    public boolean hasRightChild(int pos) {
        return pos < (n - 1) / 2;
    }

    public boolean hasLeftChild(int pos) {
        return pos < (n) / 2;
    }

    /**
     * @return Position for parent
     */
    public int parent(int pos) {
        assert pos > 0 : "Position has no parent";
        return (pos - 1) / 2;
    }

    /**
     * Insert val into heap
     */
    public void insert(E val) {
        assert n < size : "Heap is full";
        int curr = n++;
        Heap[curr] = val; // Start at end of heap
        // Now sift up until curr's parent's key > curr's key
        while ((curr != 0) && (Heap[curr].compareTo(Heap[parent(curr)]) > 0)) {
            swap(Heap, curr, parent(curr));
            curr = parent(curr);
        }
    }

    /**
     * Heapify contents of Heap
     */
    public void buildHeap() {
        for (int i = n / 2 - 1; i >= 0; i--) {
            siftdown(i);
        }
    }

    /**
     * Put element in its correct place
     */
    private void siftdown(int pos) {
        assert (pos >= 0) && (pos < n) : "Illegal heap position";
        while (!isLeaf(pos)) {
            int j = leftChild(pos);
            if ((j < (n - 1)) && (Heap[j].compareTo(Heap[j + 1]) < 0)) {
                j++; // j is now index of child with greater value
            }
            if (Heap[pos].compareTo(Heap[j]) >= 0) {
                return;
            }
            swap(Heap, pos, j);
            pos = j; // Move down
        }
    }

    /**
     * Remove and return maximum value
     */
    public E removeMax() {
        assert n > 0 : "Removing from empty heap";
        swap(Heap, 0, --n); // Swap maximum with last value
        if (n != 0) // Not on last element
        {
            siftdown(0); // Put new heap root val in correct place
        }
        return Heap[n];
    }

    /**
     * Remove and return element at specified position
     */
    public E remove(int pos) {
        assert (pos >= 0) && (pos < n) : "Illegal heap position";
        if (pos == (n - 1)) {
            n--; // Last element, no work to be done
        } else {
            swap(Heap, pos, --n); // Swap with last value
            // If we just swapped in a big value, push it up
            while ((pos > 0) && (Heap[pos].compareTo(Heap[parent(pos)]) > 0)) {
                swap(Heap, pos, parent(pos));
                pos = parent(pos);
            }
            if (n != 0) {
                siftdown(pos); // If it is little, push down
            }
        }
        return Heap[n];
    }

    /**
     * Swap two Objects in an array
     * 
     * @param A  The array
     * @param p1 Index of one Object in A
     * @param p2 Index of another Object A
     */
    public static <E> void swap(E[] A, int p1, int p2) {
        E temp = A[p1];
        A[p1] = A[p2];
        A[p2] = temp;
    }

    public String toStringBasic() {
        StringBuilder s = new StringBuilder("");
        for (int i = 0; i < n; i++) {
            s.append(Heap[i]);
            if (i + 1 < n) {
                s.append(", ");
            }
        }
        return s.toString();
    }

    private void printhelp(int rt, StringBuilder out, String padding, String pointer,
            boolean hasRightSibling) {
        if (rt >= n) {
            return;
        }
        out.append("\n");
        out.append(padding);
        out.append(pointer);
        out.append(Heap[rt]);

        StringBuilder paddingBuilder = new StringBuilder(padding);
        if (hasRightSibling) {
            paddingBuilder.append("│  ");
        } else {
            paddingBuilder.append("   ");
        }

        String paddingForBoth = paddingBuilder.toString();
        String pointerForRight = "└──";
        String pointerForLeft = (hasRightChild(rt)) ? "├──" : "└──";

        if (hasLeftChild(rt)) {
            printhelp(leftChild(rt), out, paddingForBoth, pointerForLeft, hasRightChild(rt));
        }
        if (hasRightChild(rt)) {
            printhelp(rightChild(rt), out, paddingForBoth, pointerForRight, false);
        }
    }

    public String toString() {
        if (n == 0) {
            return "";
        }

        StringBuilder out = new StringBuilder();
        out.append("\n");
        out.append(Heap[0]);

        String pointerRight = "└──";
        String pointerLeft = (hasRightChild(0)) ? "├──" : "└──";

        printhelp(leftChild(0), out, "", pointerLeft, hasRightChild(0));
        printhelp(rightChild(0), out, "", pointerRight, false);
        return out.toString();
    }

}
