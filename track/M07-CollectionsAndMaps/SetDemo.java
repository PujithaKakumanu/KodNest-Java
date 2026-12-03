// If we want  unique values storage use set interface
// Set is an Interface:under that we have 2 classes
// 1.HashSet is a class implements set interface
// 2.LinkedHashSet is a class implements set interface

// HashSet: we cann't predict the output order but duplicates are not allowed
// LinkedHashSet: Insertion order will be maintained but duplicates are not allowed


import java.util.*;
public class SetDemo {
    public static void main(String[] args){
        //HashSet hs = new HashSet();
        Set hs = new HashSet(); // Parent reference pointing to the child object

        System.out.println(hs.isEmpty());
        hs.add(10);
        hs.add(20);
        hs.add(55);
        hs.add(5);
        hs.add(999);
        hs.add(10);
        hs.add(20);

        // isEmpty()  check wheather the set is empty or not.
        System.out.println(hs.isEmpty());
        System.out.println(hs);

        // remove() elements
        hs.remove(20);
        hs.remove(999);
        System.out.println(hs);

        // clear() clear the all the elements empty set is printed when you print.
        hs.clear();
        System.out.println(hs);

        System.out.println();
        System.out.println("----------------");
        System.out.println();


        HashSet hs1 = new HashSet();
        hs1.add("Raju");
        hs1.add("rani");
        hs1.add("priya");
        hs1.add("krish");
        hs1.add("harsha");
        System.out.println(hs1);
        // size() return the how many number of elements present in the set
        System.out.println(hs1.size());

        System.out.println();
        System.out.println("----------------");
        System.out.println();        
        
        // Linked hash set: Insertion order will be maintained but duplicates are not allowed
        LinkedHashSet lhs = new LinkedHashSet();
        lhs.add(10);
        lhs.add(20);
        lhs.add(55);
        lhs.add(5);
        lhs.add(999);
        lhs.add(10);
        lhs.add(20);
        System.out.println(lhs);

        System.out.println();
        System.out.println("----------------");
        System.out.println();
        
        Set lhs1 = new LinkedHashSet();
        lhs1.add("Raju");
        lhs1.add("rani");
        lhs1.add("priya");
        lhs1.add("krish");
        lhs1.add("harsha");
        System.out.println(lhs1);
    }
}
