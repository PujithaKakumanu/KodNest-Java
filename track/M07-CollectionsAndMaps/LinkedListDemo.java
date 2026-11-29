/* List is a interface:
      arrayList class  implements list interface
      LinkedList class implements list interface

      AutoBoxing: The process of converting primitive type value  into coressponding Wrapper

*/
import java.util.*;
public class LinkedListDemo {
    public static void main(String[] args) {
       // LinkedList<Integer> list = new LinkedList<>();
        List <Integer> l = new LinkedList();
        l.add(10);
        l.add(20);
        l.add(30);
        System.out.println(l);
        //l.addFirst(15);
        l.add(0,15);
        System.out.println(l);
        LinkedList<Integer> l1 = new LinkedList();
        l1.add(55);
        l1.add(66);
        System.out.println(l1);
        l1.addFirst(12);
        System.out.println(l1);

        // Remove value 
        l.remove(0);
        system.out.println(l);
        l.remove(Integer.valueOf(20));
        System.out.println(l);
    }
    
}
