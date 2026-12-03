abstract class Program{
    abstract void display1();
    abstract void display2();
}

public class AbstractClassDemo {
    public static void main(String[] args){
        Program p = new Program(){
            void display1(){
                System.out.println("Inside display1");
            }
            void display2(){
                System.out.println("Inside display2");
            }
    };
    p.display1();
    p.display2();
       
}
}
