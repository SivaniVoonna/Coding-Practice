package main.java.java8;

import java.util.Optional;

public class OptionalDemo {
    
    public static void main(String args[])
    {
        Optional<String> name = Optional.of("Sivani");

        System.out.println("Get Method :" + name.get());

        System.out.println("isPresent : "+ name.isPresent());


        name.ifPresent(value ->
             System.out.println("ifPresent " + value.toUpperCase())
            );
        
    }
}
