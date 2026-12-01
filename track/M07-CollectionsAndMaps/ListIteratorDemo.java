// ListIterator is interface
// it is present in java.util package
// it is present in List interface
// it is present in Vector class
// it is present in LinkedList class
// it is present in ArrayList class

// ListIterator --- Forward, BackWord, Updating a listit is bidirectional
// it has 5 methods
// 1. hasNext()
// 2. hasPrevious()
// 3. next()
// 4. previous() 
// 5. set(value) 
// 6. add(value)
// 7. remove()


import java.util.*;

public class ListIteratorDemo {
    public static void main(String[] args){
        ArrayList al = new ArrayList();
        al.add(100);
        al.add(50);
        al.add(150);
        al.add(25);
        al.add(125);
        al.add(75);
        al.add(175);
        al.add(150);
        System.out.println(al);

        ListIterator lit = al.listIterator();
        //  Forward and backward traversal
        System.out.println("Forward....");
        while(lit.hasNext()){
            System.out.print(lit.next()+" ");
        }
        System.out.println();
        System.out.println("BackWord.....");
        while(lit.hasPrevious()){
            System.out.print(lit.previous()+" ");
        }
    }
    
}
