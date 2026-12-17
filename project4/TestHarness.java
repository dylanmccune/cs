/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project4;

/**
 *
 * @author mbeck
 */
public class TestHarness {

    public static void main(String[] args) {
        BST<Integer, Integer> bst = new BST<Integer, Integer>();
        Integer[] arr = { 72, 33, 35, 51, 25, 127, 159, 177, 71, 197, 135, 84, 82, 19, 81, 58, 120, 151, 67, 189, 42,
                36, 113, 55, 188, 148, 188, 121, 192, 133, 170, 195, 102, 154, 137, 147, 136, 9, 155, 181, 188, 39, 82,
                1, 139, 180, 195, 113, 32, 34, 126, 136, 175, 8, 22, 149, 0, 32, 140, 178, 91, 70, 167, 81, 21, 84, 2,
                96, 185, 77, 180, 180, 2, 115, 24, 108, 47, 17, 0, 112, 157, 89, 21, 14, 159, 70, 113, 75, 38, 154, 155,
                125, 23, 58, 98, 172, 43, 38, 49, 76 };
        System.out.print("Inserting: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + ", ");
            bst.insert(arr[i], arr[i]);
        }
        System.out.println();
        System.out.println("Tree: ");
        System.out.println(bst);
        System.out.println();

        System.out.println(
                "printGrandkidsOfThrees (expected output): 25 35 84 159 19 32 34 51 0 8 14 36 47 58 39 43 49 38 38 81 82 113 121 75 102 113 126 84 96 112 133 151 170 197 148 154 140 167 175 189 181 188 195 180 195");
        System.out.print("  printGrandkidsOfThrees (actual output): ");
        printGrandkidsOfThrees(bst.root());
        System.out.println();
        System.out.println();

        System.out.println("printGreatGrandparents (expected output): 72 33 25 19 51 127 84 120 113 159 151 177 189");
        System.out.print("  printGreatGrandparents (actual output): ");
        printGreatGrandparents(bst.root());
        System.out.println();
        System.out.println();

        System.out.println("height (expected): 11");
        System.out.println("  height (actual): " + bst.height());
        assert bst.height() == 11 : "error in height() method, expected 11, got " + bst.height();

        BST<Integer, Integer> small = new BST<>();
        small.insert(12, 12);
        small.insert(5, 5);
        small.insert(2, 2);
        small.insert(6, 6);
        small.insert(3, 3);
        small.insert(0, 0);
        small.insert(50, 50);
        small.insert(65, 65);
        small.insert(24, 24);
        System.out.println(small.toString());
        System.out.println("Height: " + small.height());
        printGrandkidsOfThrees(small.root());
        System.out.println();
        System.out.println(countGreatGrandkids(small.root()));

        System.out.println("Testing MaxHeap...");

        MaxHeap<Integer> heap = new MaxHeap<>(new Integer[10], 0, 10);

        assert heap.toString() == "" : "empty heap toString() should return empty string, got " + heap.toString();
        assert heap.heapSize() == 0 : "empty heap should have size 0, got " + heap.heapSize();
        for (int i = 0; i < 10; i++) {
            heap.insert(i);
            assert heap.heapSize() == i + 1 : "Expected heap to have size of " + (i + 1) + ", got " + heap.heapSize();
        }
        System.out.println("Heap toSting(): " + heap.toStringBasic());
        assert heap.toStringBasic().strip().equals("9, 8, 5, 6, 7, 1, 4, 0, 3, 2") : "Error in heap toString, got " + heap.toStringBasic();

        for (int i = 9; i >= 0; i--) {
            int n = heap.removeMax();
            assert heap.heapSize() == i : "Expected heap to have size of " + i + ", got " + heap.heapSize();
            assert n == i : "Error in removeMax; expected " + i + ", got " + n;
        }

        heap.insert(null);

        Integer[] arr2 = { 3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5 };

        MaxHeap<Integer> heap2 = new MaxHeap<>(arr2, arr2.length, arr2.length);
        System.out.println("Heap2 toString(): " + heap2.toString());

        System.out.println("Testing MinHeap...");

        MinHeap<Integer> minHeap = new MinHeap<>(new Integer[10], 0, 10);

        assert minHeap.toString() == "" : "empty heap toString() should return empty string, got " + minHeap.toString();
        assert minHeap.heapSize() == 0 : "empty heap should have size 0, got " + minHeap.heapSize();
        for (int i = 0; i < 10; i++) {
            minHeap.insert(i);
            assert minHeap.heapSize() == i + 1 : "Expected heap to have size of " + (i + 1) + ", got " + minHeap.heapSize();
        }
        System.out.println("Heap toSting(): " + minHeap.toString());
        assert minHeap.toStringBasic().equals("0, 1, 2, 3, 4, 5, 6, 7, 8, 9") : "Error in heap toString";

        for (int i = 0; i < 10; i++) {
            int n = minHeap.removeMin();
            assert minHeap.heapSize() == 9 - i : "Expected heap to have size of " + (9 - i) + ", got " + minHeap.heapSize();
            assert n == i : "Error in removeMin; expected " + i + ", got " + n;
        }

        minHeap.insert(null);

        MinHeap<Integer> minHeap2 = new MinHeap<>(arr2, arr2.length, arr2.length);
        System.out.println("Heap2 toString(): " + minHeap2.toString());

    }

    public static void printGrandkidsOfThrees(BSTNode<Integer, Integer> rt) {
        if (rt != null) {
            if (rt.element() % 3 == 0) {
                printGrandkids(rt);
            }
            if (rt.left() != null) {
                printGrandkidsOfThrees(rt.left());
            }
            if (rt.right() != null) {
                printGrandkidsOfThrees(rt.right());
            }
        }
    }

    public static void printGrandkids(BSTNode<Integer, Integer> rt) {
        if (rt != null) {
            if (rt.left() != null) {
                if (rt.left().left() != null) {
                    System.out.print(rt.left().left().element() + " ");
                }
                if (rt.left().right() != null) {
                    System.out.print(rt.left().right().element() + " ");
                }
            }

            if (rt.right() != null) {
                if (rt.right().left() != null) {
                    System.out.print(rt.right().left().element() + " ");
                }
                if (rt.right().right() != null) {
                    System.out.print(rt.right().right().element() + " ");
                }

            }
        }
    }

    public static void printGreatGrandparents(BSTNode rt) {
        if (countGreatGrandkids(rt) >= 4) {
            System.out.print(rt.element() + " ");
        }
        if (rt.left() != null) {
            printGreatGrandparents(rt.left());
        }
        if (rt.right() != null) {
            printGreatGrandparents(rt.right());
        }

    }

    public static int countGreatGrandkids(BSTNode rt) {
        if (rt == null || rt.isLeaf()) {
            return 0;
        }
        int count = 0;
        if (rt.left() != null) {
            count += countGrandKids(rt.left());
        }
        if (rt.right() != null) {
            count += countGrandKids(rt.right());
        }
        return count;
    }

    public static int countGrandKids(BSTNode rt) {
        if (rt == null || rt.isLeaf()) {
            return 0;
        }
        int count = 0;
        if (rt.left() != null) {
            count += countKids(rt.left());
        }
        if (rt.right() != null) {
            count += countKids(rt.right());
        }
        return count;
    }

    public static int countKids(BSTNode rt) {
        if (rt == null || rt.isLeaf()) {
            return 0;
        }
        int count = 0;
        if (rt.left() != null) {
            count++;
        }
        if (rt.right() != null) {
            count++;
        }
        return count;
    }
}
