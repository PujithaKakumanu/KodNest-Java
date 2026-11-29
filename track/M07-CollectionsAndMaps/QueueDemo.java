// Queue Interface -> FIFO --> First in First Out
// Queue : Insertion-> rearend, deletion -> frontend (only one side) 
// Linked List is based on Queue 
// Array deque is based on Queue
// duplictes are allowed.
// Inbetween/middle  insertion and deletion  are not allowed

// Double Ended Queue (DEQUE): Insertion and Deletion can be done at both frontend(begining) and rearend(ending).

import java.util.*;

public class QueueDemo {
    public static void  main(String[] args){
        // LinkedList is also part of Queue
        Queue q = new LinkedList();
        q.add(10);
        q.add(20);
        q.add(30);
        System.out.println(q);
        
        ArrayDeque ad = new ArrayDeque();
        ad.add(10);
        ad.add(20);
        ad.add(30);
        ad.addFirst(99);
        ad.addFirst(88);
        ad.addFirst(77);

        System.out.println(ad);

        // Removeing the elements at begining
        System.out.println(ad.remove());
        System.out.println(ad.removeFirst());
        System.out.println(ad);

       // Removeing the elements at ending
        System.out.println(ad.removeLast());
        System.out.println(ad);

        System.out.println(ad.removeLast());
        System.out.println(ad);

        // Removeing the elements at begining
        System.out.println(ad.poll());
        System.out.println(ad);
        System.out.println(ad.pollFirst());
        System.out.println(ad);

        // remove() and poll() are same but,
        // remove() throws exception when the deque is empty 
        // and poll() returns null when the deque is empty 

        // System.out.println(ad.remove()); // NoSuchElementException
        System.out.println(ad.poll()); // null

        System.out.println();
        System.out.println("---------------------");
        System.out.println();


        // ArrayDeque ad = new ArrayDeque();
        ad.add(10);
        ad.add(20);
        ad.add(30);
        ad.addFirst(40);
        ad.addFirst(50);
        ad.addFirst(60);

        System.out.println(ad);
        
        System.out.println(ad.poll());
        System.out.println(ad);

        // peek(), peekFirst() return the begining element without removeing
        System.out.println(ad.peek());
        System.out.println(ad.peekFirst());

        //return last element without removeing
        System.out.println(ad.peekLast());
        System.out.println(ad);

        // After blocking the queue we can't add elements
        // offer() ---> return false if inserion fails
        // add() ---> throws an exception if inserion fails

        // Both offer() and add() methods adding(inserting) the elements at end
        ad.offer(999); 
        ad.add(100);
        System.out.println(ad);
    }

}
