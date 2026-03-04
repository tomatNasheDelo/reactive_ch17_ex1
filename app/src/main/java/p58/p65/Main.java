package p58.p65;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class Main {


    public static void main(String[] args) {

        Date date2 = new Date();
        
        LocalDateTime l1 = LocalDateTime.now();
        System.out.println(" l1 :"+l1);
        System.out.println(" Date :"+date2);
        System.out.println("----------------------------");
        System.out.println("Working with Date: ");
        Date date = new Date();
        Date dateAfterAddingYears = DateTimes.addOrSubstractYears(date, 2);
        Date dateAfterSubstractingYears = DateTimes.addOrSubstractYears(date, -2);
        System.out.println("Before adding 2 years: "+date
            +"\nAfter adding 2 years: "+dateAfterAddingYears 
            +"\nAfter substructing 2 years: "+dateAfterSubstractingYears);

        Date dateAfterAddingHours = DateTimes.addOrSubstractHours(date, 5);
        Date dateAfterSubstractionHours = DateTimes.addOrSubstractHours(date, -5);
        System.out.println("\nBefore adding 48 hours: "+date 
            +"\nAfter adding  5 hours: "+dateAfterAddingHours 
            +"\nAfter substracting 5 hours: "+dateAfterSubstractionHours);
        System.out.println("----------------------------8-");

        System.out.println("\nWorking with LocalDateTime (similar for LocalDate, ZonedDateTime, OffsetDateTime)");
        LocalDateTime ldt = LocalDateTime.now();
        //System.out.println("  ldt :"+ldt.atZone());

        LocalDateTime ldtAfterAddingMinutes = ldt.plusMinutes(10);
        LocalDateTime ldtAfterSubstractingMinutes = ldt.minusMinutes(10);
        System.out.println("Before adding 10 minutes: "+ldt 
            +"\nAfter adding 10 minutes: "+ldtAfterAddingMinutes+"\nAfter substracting 10 minutes: "+
            ldtAfterSubstractingMinutes
        );

        System.out.println("\nWorking with Instant: ");
        Instant timestamp = Instant.now();
      //  System.out.println(" timestamp :"+timestamp.ge);
      System.out.println(" offset :"+OffsetDateTime.now().getOffset());
        ZoneId zone = ZoneId.of("Europe/Moscow");
          Instant timestamp2 = Instant.now();
           ZonedDateTime result
            = timestamp2.atZone(zone);

            System.out.println(" offset Eur Mosk :"+result);


        Instant timestampAfterAddingHours = timestamp.plus(5, ChronoUnit.HOURS);
        Instant timestampAfterSubstractingHours = timestamp.minus(5, ChronoUnit.HOURS);
        System.out.println("Before adding 5 hours: "+timestamp 
            +"\nAfter adding 5 hours: "+timestampAfterAddingHours
            +"\nAfter substracting 5 hours: "+timestampAfterSubstractingHours
        );


        
        
        

    }
    
}
