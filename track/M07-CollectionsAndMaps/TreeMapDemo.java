

import java.util.*;

public class TreeMapDemo {

    public static void main(String[] args){

        TreeMap<Integer,String> tm = new TreeMap();

        tm.put(30,"Krish");
        tm.put(10,"ram");
        tm.put(20,"arjun");
        System.out.println(tm);

        System.out.println("retrive using Adv-For-loop....");
        
        for(Map.Entry<Integer,String> entry : tm.entrySet()){
            System.out.println(entry.getKey()+" = "+entry.getValue());
        }
    }
    
}
