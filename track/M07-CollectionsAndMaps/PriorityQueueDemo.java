// PriorityQueue by default follows min Heap
// It does not allow duplicates
// It does not allow null values
// PriorityQueue does not maintain insertion order

// if I want to display The least element at the begining  go with the PriorityQueue
// priority wise it will remove not by the inserion order

import java.util.*;

public class PriorityQueueDemo {
    public static void main(String[] args){
        PriorityQueue pq = new PriorityQueue();
        pq.add(30);
        pq.add(10);
        pq.add(20);
        System.out.println(pq);

        pq.add(99);
        pq.add(50);
        System.out.println(pq);

        pq.add(5);
        System.out.println(pq);

        pq.add(100);
        System.out.println(pq);

        pq.add(45);
        System.out.println(pq);

        pq.add(1);
        System.out.println(pq);

        // remove by priority not by insertion order
        System.out.println(pq.remove()); // 1
        System.out.println(pq.remove()); // 5
        System.out.println(pq.remove()); // 10
        System.out.println(pq.remove()); // 20
        System.out.println(pq.remove()); // 30

        System.out.println(pq);

    }
}
