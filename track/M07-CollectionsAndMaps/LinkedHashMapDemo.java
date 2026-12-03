// LinkedHashMap: 

import java.util.*;

public class LinkedHashMapDemo {

    public static void main(String[] args){

        LinkedHashMap<Integer,String> lhm = new LinkedHashMap();

        lhm.put(30,"Krish");
        lhm.put(10,"ram");
        lhm.put(20,"arjun");
        System.out.println(lhm);

        System.out.println("retrive using Adv-For-loop....");
        
        for(Map.Entry<Integer,String> entry : lhm.entrySet()){
            System.out.println(entry.getKey()+" = "+entry.getValue());
        }
    }
    
}
