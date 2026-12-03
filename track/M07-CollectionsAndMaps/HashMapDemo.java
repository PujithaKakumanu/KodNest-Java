import java.util.*;

public class HashMapDemo {

    public static void main(String[] args){

        HashMap<Integer,String> hm = new HashMap();

        hm.put(30,"Krish");
        hm.put(10,"ram");
        hm.put(20,"arjun");
        System.out.println(hm);

        System.out.println("retrive using Adv-For-loop....");
        
        for(Map.Entry<Integer,String> entry : hm.entrySet()){
            System.out.println(entry.getKey()+" = "+entry.getValue());
        }
    }
    
}
