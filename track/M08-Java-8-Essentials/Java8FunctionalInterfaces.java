// Java 8 Functional Interfaces
// Functional Interface is an interface that has only one abstract method 
// FunctionalInterfaceAnnotation-->@FunctionalInterface
// Anonymous class: Creating an object of a class without creating a class
// Lambda expression: Creating an object of a class without creating a class

// Syntax: (parameter list)->expression or (parameter list)->{statement list};

@FunctionalInterface
interface ProgramInterface {
    void display(int a, int b);
}

public class Java8FunctionalInterfaces {
    public static void main(String[] args){
        ProgramInterface p = (a,b) -> {
            System.out.println("Sum : "+(a+b));
        };
        p.display(10, 20);

    }
}
