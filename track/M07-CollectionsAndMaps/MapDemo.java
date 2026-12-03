// Map is a Interface - HashMap(is a class implementing Map), LinkedHashMap,(is a class extends HashMap and implements Map), TreeMap (is a class implementing Map)
// it stores data in the form of Key-Value pair

import java.util.*;
class Students {
    int roll;
    String name;
    double marks;

    Students(int roll, String name, double marks){
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString(){
        return roll+" "+name+" "+marks;
    }
}

public class MapDemo {

    public static void main(String[] args) {

        Students s1 = new Students(11,"Priya",98);
        Students s2 = new Students(12,"Pooja",99);
        Students s3 = new Students(13,"raju",97);
        HashMap hm = new HashMap();
        hm.put(1,s1);
        hm.put(2,s2);
        hm.put(3,s3);
        System.out.println(hm);

   // fetching keys from map
        System.out.println("keys....");
        Set res1 = hm.keySet();
        Iterator itr1 = res1.iterator();
        while(itr1.hasNext()){
            System.out.println(itr1.next());
        }

   // fetching values from map
        System.out.println("Values......");
        Collection res2 = hm.values();
        Iterator itr2 = res2.iterator();
        while(itr2.hasNext()){
        System.out.println(itr2.next());
        }

  // fetching key and value from map
        System.out.println("Key-Values......");
        Set res3 = hm.entrySet();
        Iterator itr3 = res3.iterator();
        while(itr3.hasNext()){
            System.out.println(itr3.next());
        }

        // featching data using some useful built-in methods
        System.out.println(hm.get(1));          // fetching based on key
        System.out.println(hm.containsKey(2));  // check if key is present
        System.out.println(hm.containsKey(10));
        System.out.println(hm.get(10));         // if key is not present it returns null


        HashMap<Integer,String> hm1 = new HashMap();
        hm1.put(1,"anu");
        hm1.put(2,"priya");
        hm1.put(3,"raju");
        hm1.put(4,"rani");
        System.out.println(hm1);
        
    }
}