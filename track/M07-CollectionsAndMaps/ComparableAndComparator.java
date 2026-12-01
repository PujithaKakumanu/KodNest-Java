// Comparable is an interface--> used to sort objects of a class based on their natural ordering
// Comparator is an interface--> used to sort objects of a class based on a custom ordering
// 


import java.util.*;
class Person implements Comparable<Person> {

    int age;
    String name;

    public Person(int age ,String name){
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString(){
        return age+ " " +name ;
    }

    @Override
    public int compareTo(Person other){
        return this.age - other.age;
    }
}

public class ComparableAndComparator {
    public static void main(String[] args){
        Person p1 = new Person(25,"Arjun");
        Person p2 = new Person(20,"Harsha");
        Person p3 = new Person(19,"Krishna");
        Person p4 = new Person(22,"Ram");

        ArrayList al = new ArrayList();
        al.add(p1);
        al.add(p2);
        al.add(p3);
        al.add(p4);

        System.out.println("Before sorting.....");
        System.out.println(al);
        Collections.sort(al);
        System.out.println("After sorting.....");
        System.out.println(al);
    }
    
}
