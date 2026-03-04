package p58.p62;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;

public class Main {



    public static void main(String[] args) {
        
        Clock clock = Clock.systemUTC();

        System.out.println(" clock :"+clock.instant());
        System.out.println(" clock :"+clock.millis());
        System.out.println(" clock :"+clock.getZone());

        System.out.println("-----------------");
        Instant timestamp = Instant.now();
        System.out.println("Timestamp: "+timestamp);

        Instant timestampFromString = Instant.parse("2019-02-24T14:31:33.197021300Z");
        System.out.println("\nTimestamp from string: "+timestampFromString);
        
        Instant tenMinutesEarlier = Instant.now().minus(10, ChronoUnit.MINUTES);
        System.out.println("Ten minutes earlier: "+tenMinutesEarlier);

        Instant timestamp1 = Instant.now();
        Instant timestamp2 = timestamp1.plusSeconds(10);
        Instant t3 = timestamp1.plusSeconds(30);
        boolean isAfter = t3.isAfter(timestamp2);
        System.out.println(t3+" is "+(isAfter ? "" : "not ")+ "before "+timestamp2);
                           //переменная = условие ? [код при true] : [код при false];

        boolean isBefore = timestamp1.isBefore(timestamp2);
        System.out.println(timestamp1+" is "+(isBefore ? "" : "not ")+ " before "+timestamp2);

        long difference = timestamp1.until(timestamp2, ChronoUnit.SECONDS);
        System.out.println("Between "+timestamp1 +" and "+timestamp2+" there are "+difference + " seconds ");

         //convert Instance to Instants L45

         LocalDateTime ldt = LocalDateTime.ofInstant(Instant.now(), ZoneOffset.UTC);
         System.out.println("\nInstant to LocalDateTime: "+ldt);

         Instant instantLDT = LocalDateTime.now().toInstant(ZoneOffset.ofHours(+2));
         System.out.println("LocaleDateTime to Instant: "+instantLDT);

           ZoneOffset offset1 = ZoneOffset.of("+02:00");
        System.out.println("+02:00 offset: " + offset1);

        //  Instant instantLDT2 = LocalDateTime.now().toInstant(ZoneOffset.of("+2:00"));
        //  System.out.println("LocaleDateTime2 to Instant: "+instantLDT2);
        ZonedDateTime zdt = Instant.now().atZone(ZoneId.of("Europe/Paris"));
        System.out.println("Instant to ZonedDateTime: "+zdt+" (offset: "+zdt.getOffset()+")");

        Instant instantZDT = LocalDateTime.now().atZone(ZoneId.of("Europe/Paris")).toInstant();
        System.out.println("ZonedDateTime to Instant: "+instantZDT);

        OffsetDateTime odt = Instant.now().atOffset(ZoneOffset.of("+02:00"));      
        System.out.println("Instant to OffsetDateTime: "+odt+" (offset: "+odt.getOffset()+")");

        System.out.println("****************");

        Instant instantDDT = LocalDateTime.now().atOffset(ZoneOffset.of("+02:00")).toInstant();
        System.out.println("OffsetDateTime to Instant: "+instantDDT);



         
    }
    
}
