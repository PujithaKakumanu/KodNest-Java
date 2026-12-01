// Collections utility class - helps to perform various operations on collections
// some useful methods are: binarySearch(), shuffle(), swap(), frequency()


import java.util.*;

public class CollectionsUtilities {
    public static void main(String[] args) {

    //creating ArrayList and adding elements    
        ArrayList al = new ArrayList();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(30);
        al.add(40);
        al.add(50);
        System.out.println(al);


        // Binary search --> Search wheather the element is present or not in the sorted arraylist
        System.out.println("Binary Search...");
        int result = Collections.binarySearch(al,50);
        System.out.println("Element found at index: "+result);
        System.out.println();


        // shuffle  --> random order
        Collections.shuffle(al);
        System.out.println(al);
        System.out.println();

        // swap --> swap elements
        Collections.swap(al,0,2);
        System.out.println(al);
        System.out.println();

        // frequency --> count of elements
        al.add(10);
        al.add(10);
        al.add(20);
        int count = Collections.frequency(al,10);
        System.out.println("Frequency of number is: "+count);

    }
}