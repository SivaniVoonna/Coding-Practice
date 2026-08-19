package main.java.java8;

@FunctionalInterface
interface Greet {
    void SayHello();

    default void show() {
        System.out.println("Default method");
    }

    static void info() {
        System.out.println("Static method");
    }

}

@FunctionalInterface
interface Calculate
{
    int square(int n);
}

public class FunctionalInterfaceDemo {

    // Functional Interface has exactly one abstract method , zero or more static methods and zero or mpre
    //default methods

    public static void main(String[] args) {

        Greet greet = () -> System.out.println("Hello Sivani");
        greet.SayHello();
    

        System.out.println("Find square");

        Calculate calc = (n) -> n*n;

        System.out.println(calc.square(5));

        greet.show();

        Greet.info();
} 
    
}



