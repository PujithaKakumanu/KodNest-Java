// Iterable is an interface which is present in java.util package
// It is implemented by Collection interface
// It is implemented by List interface
// It is implemented by Set interface
// It is implemented by Queue interface
// It is implemented by Map interface
// Methods in Iterable interface:
// 1. Iterator methods: iterator() , hasNext(),next(),remove()
// 2. forEach(Consumer<? super T> action)
// 3. spliterator()  
// 4. forEachRemaining(Consumer<? super E> action)


import java.util.*;
public class IterableInterfaceDemo {
    public static void main(String[] args) {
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

        System.out.println("Using for-loop....");
        for(int i= 0; i<al.size();i++){
            System.out.print(al.get(i)+" ");
        }
        System.out.println();
        System.out.println("Using Adv_forloop...");
        for(Object x :al){
            System.out.print(x+" ");
        }
        System.out.println();
        System.out.println("Using Iterator....");
        Iterator itr =  al.iterator();
        while(itr.hasNext()){
            System.out.print(itr.next()+" ");
        }
        
    }
}