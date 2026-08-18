package main.java.java8;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.Consumer;
import java.util.function.Function;
public class Lambda {
    public static void main(String args[])
    { 
    // print each element of array 
    List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);
    numbers.forEach(n -> System.out.println(n));

    // Lambda with comparator
    System.out.println("Lambda with Comparator -- sorting names");

    List<String> names = Arrays.asList("Sivani", "Surendra","Arya");
    Collections.sort(names,(a,b) -> a.compareTo(b));
    names.forEach(name -> System.out.println(name));

    //Functional interfaces - A functional interface has only one abstract method.

    /*** 
 common functional interfaces

    Predicate<T>
    Function<T,R>
    Consumer<T>
    Supplier<T>

**/
    //Lambda with Predicate 
    //Predicate<T> takes an input and returns boolean and T is input type

    System.out.println("Lambda with Predicate ");

    Predicate<Integer> isEven = n -> n%2==0;

    System.out.println("is 10 even: "+ isEven.test(10));
    System.out.println("is 5 even: "+ isEven.test(5));

    //Lambda with consumer
    //Consumer<T> accepts a value but doesn't return anything.

    System.out.println("Lambda with Consumer ");
    Consumer<String> print = name -> System.out.println("name is :" + name);

    print.accept("sivani voonna");
    print.accept("Java Developer");

    //Lambda with Function <T,R> 
    //Function<T, R> takes one type and returns another type.

    System.out.println("Lambda with Function");

    Function<String,Integer> findLength = name -> name.length();

    System.err.println(findLength.apply("Sivani Voonna"));
    System.out.println(findLength.apply("Microservices"));

    // Lambda with Supplier 
    // Supplier<T> doesn't take an argument but returns a value.
    
    System.out.println("Lambda with Supplier");
    Supplier<String> message = () -> "Hello Java";

    System.out.println(message.get());

    }
}
