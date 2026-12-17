package heaps;

import java.util.ArrayList;
import java.util.Collections;

public class Heap {
    public static void main(String[] args) {
    
        Heap heap = new Heap();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int size = arrayList.size();
        heap.insert(arrayList, 3);
        heap.insert(arrayList, 4);
        heap.insert(arrayList, 9);
        heap.insert(arrayList, 5);
        heap.insert(arrayList, 2);
        
        System.out.println("Max Heap Array: ");
        heap.printArray(arrayList, size);
        
        heap.deleteNode(arrayList, 4);
        System.out.println("After deleting an element: ");
        heap.printArray(arrayList, size);
    }
    void heapify(ArrayList<Integer> hT, int i) {
        int size = hT.size();
        int largest = i;
        int l = 2 * i + 1;
        int r = 2 * i + 2;
        
        if (l < size && hT.get(l) > hT.get(largest)) {
            largest = l;
        }
        
        if (r < size && hT.get(r) > hT.get(largest)) {
            largest = r;
        }
        
        if (largest != i) {
            // Swapping keeps both values; only the displaced parent can still be out of order.
            Collections.swap(hT, i, largest);
            heapify(hT, largest);
        }
    }
    
    void insert(ArrayList<Integer> hT, int newNum) {
        hT.add(newNum);
        // The new leaf can only be larger than its ancestors, not its siblings.
        int child = hT.size() - 1;
        while (child > 0) {
            int parent = (child - 1) / 2;
            if (hT.get(parent) >= hT.get(child)) {
                break;
            }
            Collections.swap(hT, child, parent);
            child = parent;
        }
    }
    
    void deleteNode(ArrayList<Integer> hT, int num) {
        int i = hT.indexOf(num);
        if (i == -1) {
            return;
        }
        Collections.swap(hT, i, hT.size() - 1);
        hT.remove(hT.size() - 1);
        for (int j = hT.size() / 2 - 1; j >= 0; j--) {
            heapify(hT, j);
        }
    }
    
    void printArray(ArrayList<Integer> arrayList, int size) {
        for (Integer i : arrayList) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
