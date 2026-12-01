import java.util.*;

// Target class can't be modified , so we use external class to compare objects -->(implements comparator)
class Persons{
    int age;
    String name;
    public Persons(int age, String name) {
        super();
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString(){
        return age+ " " +name ;
    }

}

class SortingHelper implements Comparator<Persons>
{
	@Override
	public int compare(Persons obj1, Persons obj2)

	{
		//return obj1.roll - obj2.roll; // asscinding order
		return obj2.age - obj1.age; // descending order
	}
}

public class ComparatorDemo {
    public static void main(String[] args) {

        Persons p1 = new Persons(25,"Arjun");
        Persons p2 = new Persons(20,"Harsha");
        Persons p3 = new Persons(19,"Krishna");
        Persons p4 = new Persons(22,"Ram");

        ArrayList al = new ArrayList();
        al.add(p1);
        al.add(p2);
        al.add(p3);
        al.add(p4);

        SortingHelper sh  = new SortingHelper();
        System.out.println("Before sorting.....");
        System.out.println(al);
        Collections.sort(al,sh);
        System.out.println("After sorting.....");
        System.out.println(al);
    }
    
}
