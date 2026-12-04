package main.java.java8;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class DateTime {

    public static void main(String[] args) {
    
    
    LocalDate today = LocalDate.now();
    System.out.println(today);
    System.out.println(today.plusDays(5));
    System.out.println(today.minusMonths(1));



    LocalTime time = LocalTime.now();
    System.out.println(time);
    System.out.println(time.plusHours(2));


   
    LocalDateTime now = LocalDateTime.now();
    System.out.println(now);
    System.out.println(now.plusDays(7));


    ZonedDateTime londonTime = ZonedDateTime.now(ZoneId.of("Europe/London"));
    System.out.println(londonTime);


    Instant timestamp = Instant.now();
    System.out.println(timestamp);

    
    LocalDate date = LocalDate.now();
    DateTimeFormatter formatter =
    DateTimeFormatter.ofPattern("dd-MM-yyyy");
    System.out.println(date.format(formatter));
}

}
