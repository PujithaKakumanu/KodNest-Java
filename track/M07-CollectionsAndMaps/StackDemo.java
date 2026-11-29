// Stack ---> LIFO (Last In First Out)
// ArrayDeque as a stack implemntation

// push() -- add items/elements
// pop() -- remove item which is on the top
// peek() --  return the top element
// isEmpty() -- check stack is empty or not
// size() -- return the size of the stack(no.of items present in stack)



import java.util.*;

public class StackDemo {
    public static void main(String[] args){
        ArrayDeque ad = new ArrayDeque();

        ad.push(10);
        ad.push(20);
        ad.push(30);
        ad.push(40);
        ad.push(50);
        ad.push(60);  // output: 60 50 40 30 20 10
        System.out.println(ad);

        System.out.println(ad.pop());
        System.out.println(ad.pop());
        System.out.println(ad.pop());
        System.out.println(ad.pop());
        System.out.println(ad.pop());
        System.out.println(ad.pop());
        System.out.println(ad);


        // System.out.println(ad.remove()); // NoSuchElementException
        System.out.println(ad.poll());  // null
        // System.out.println(ad.pop());  // NoSuchElementException

        System.out.println(ad.isEmpty());
        ad.push("puja");
        ad.push("priya");
        ad.push("rani");
        ad.push("raju");
        ad.push("krish");
        System.out.println(ad);
        System.out.println(ad.peek());
        System.out.println(ad.isEmpty());

        while(!ad.isEmpty()){
            // System.out.println(ad.peek()); // loop run infinity times 
            System.out.println(ad.pop());
        }
        System.out.println(ad.isEmpty());
        System.out.println(ad);
    }
    
}
