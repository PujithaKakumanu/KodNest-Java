//  Collectons class methods
//  sort(), reverse(), shuffle(), max(), min(), binarySearch()
//  Collection is a utility class for collection framework.

import java.util.*;

public class CollectionsMethodsDemo {
    public static void main(String[] args){
        ArrayList al = new ArrayList();
        al.add(50);
        al.add(10);
        al.add(30);
        al.add(40);
        al.add(20);
        System.out.println("Before sorting....");
        System.out.println(al);

        Collections.sort(al);

        System.out.println("After sorting....");
        System.out.println(al);

        System.out.println(Collections.max(al));
        System.out.println(Collections.min(al));

        ArrayList al1 = new ArrayList();
        al1.add("Raju");
        al1.add("Rani");
        al1.add("priya");
        al1.add("Banu");
        al1.add("chandu");
        System.out.println("Before sorting....");
        System.out.println(al1);

        Collections.sort(al1);

        System.out.println("After sorting....");
        System.out.println(al1);

    }
    
}
