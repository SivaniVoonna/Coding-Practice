package main.java.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Streams {
    public static void main(String[] args) {
        
        List<Integer> numbers = Arrays.asList(10,15,1,77,98,134,654);

        numbers.stream().forEach(number ->System.out.println(number));

        // filter() --- to apply some condition on stream

        System.out.println("print numbers greater than 10");
        numbers.stream().filter(number -> number >10 ).forEach(System.out::println);

        // map() ---- transform elements

        System.out.println("multiply each number of stream with 5");

        numbers.stream().map(number -> number*5).forEach(System.out::println);

        //filter() + map() --- apply a condition and then transformation

        System.out.println("print square of all even numbers");

        numbers.stream().filter(number -> number%2==0).map(number -> number*number).forEach(System.out::println);

        //collect() --- convert stream back to list

        System.out.println("Collect all odd numbers into the list");

       List<Integer> result = numbers.stream().filter(number -> number % 2 != 0).collect(Collectors.toList());
       result.forEach(System.out::println);
    }
    
}
