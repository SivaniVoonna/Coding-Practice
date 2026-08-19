package main.java.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Streams {
    public static void main(String[] args) {
        
        List<Integer> numbers = Arrays.asList(10,15,1,77,98,134,654,10);

        // crete or process stream --- stream() method

        numbers.stream().forEach(number ->System.out.println(number));

        // filter() --- to apply some condition on stream

        System.out.println("print numbers greater than 10");
        numbers.stream().filter(number -> number > 10 ).forEach(System.out::println);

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

       //sorted --- to sort elements using streams

       System.out.println(" sort the numbers using sorted()");

       //ascending order
       numbers.stream().sorted().forEach(System.out::println);

       //descending order

       System.out.println("Descending sorting");

       numbers.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);


       //distinct -- remove duplicates from the stream

       System.out.println("process only distinct numbers ");

       numbers.stream().distinct().forEach(System.out::println);

       //limit --- get the first few elements

       System.out.println(" Limit first 3 elements of the stream");
       numbers.stream().limit(3).forEach(System.out::println);

       //skip() --- skip first 3 elements 
        
       System.out.println(" Skip first 3 elements of the stream");
       numbers.stream().skip(3).forEach(System.out::println);

       //groupingBy() --- to group elements based on a criteria 

       System.out.println("Grouping names based on the length of string");

       List<String> names = Arrays.asList("Sivani","Surendra","Arya","Sai","Madhu","Satya");

       Map<Integer,List<String>> result1 = names.stream().collect(Collectors.groupingBy(String :: length));

       System.out.println(result1);

       //partiotioning by --- divide elements based on some criteria 

       System.out.println("Partition all the names into 2 groups based on some condition length > 5 or not ");

       Map< Boolean,List<String>> result3= names.stream().collect(Collectors.partitioningBy(name -> name.length() > 5));

       System.out.println(result3);


       //count() --- get count of numbers that are greater than 15

       System.out.println(" get count of numbers that are greater than 15");

       long count = numbers.stream().filter(number -> number>15).count();

       System.out.println(count);

       //min() -- get min value

       System.out.println("Get minimum of streams");

       Optional<Integer> min =numbers.stream().min(Integer :: compareTo);

        System.out.println(min);

        //max() -- get max value

        System.out.println("Get maximum of streams");

        Optional<Integer> max = numbers.stream().max(Integer :: compareTo);

        System.out.println(max);

        //sum() --- sum of numbers

        System.out.println("Get sum of streams");

        int sum = numbers.stream().mapToInt(Integer :: intValue).sum();

        System.out.println(sum);

        //average() -- find avaerage

        System.out.println("average of stream");

        double average = numbers.stream().mapToInt(Integer:: intValue).average().orElse(0);

        System.out.println(average);

        //anyMatch()

        System.out.println("Find if there is any matching value for condition and returns true if satisfied");

        boolean resultAnyMatch = numbers.stream().anyMatch(number -> number >10);

        System.out.println(resultAnyMatch);

        //allMatch()

        System.out.println("Checks the streams and validates if all entries satisfy the condition");

        boolean allMatchResult = numbers.stream().allMatch(number -> number >5);

        System.out.println(allMatchResult);

        //noneMatch()

        System.out.println("Returns trues if none of the stream entries satisfy the condition");

        boolean noneMatchResult = numbers.stream().noneMatch(number -> number>0);

        System.out.println(noneMatchResult);


        //findFirst()

        System.out.println("find first element in stream that satisfies the filter");

        int result4 = numbers.stream().filter(num -> num %2 == 0).findFirst().orElse(0);

        System.out.println(result4);

        //reduce () - reduce() combines multiple elements of a Stream into a single result, such as a sum, product, maximum, minimum, or concatenated value.

        System.out.println("Using reduce function find longest string in list of strings");

        String longest = names.stream().reduce("", (string1, string2) -> (string1.length() > string2.length()) ? string1 : string2);

        System.out.println(longest);

        /*
        
        Internally, it will compare first with with "" and will return first string and then

        Arrays.asList("Sivani","Surendra","Arya","Sai","Madhu","Satya");

        "" & Sivani = Sivani
        Sivani & Surendra = Surendra
        Surendra & Arya = Surendra
        Surendra & Sai = Surendra
        Surendra & Madhu = Surendra
        Surendra & Satya = Surendra

        And will finally return Surendra
                
        */

    }
    
}
