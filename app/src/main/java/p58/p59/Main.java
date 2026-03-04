package p58.p59;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class Main {


    public static void main(String[] args) {
        

        System.out.println("Before JDK 8:");

        Date date = new Date();
        System.out.println(" date :"+date);

        SimpleDateFormat formatterD1 = new SimpleDateFormat("yyyy-MM-dd");
        String d1 = formatterD1.format(date);
        System.out.println(d1);

        SimpleDateFormat formatterD2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String d2 = formatterD2.format(date);

        System.out.println("   d2 :"+d2);

        SimpleDateFormat formatterD3 = new SimpleDateFormat("E MMM yyyy HH:mm:ss.SSSZ");
        String d3 = formatterD3.format(date);
        System.out.println(" d3 :"+d3);

        System.out.println("\n Starting with JDK 8:");

        LocalDate localDate = LocalDate.now();
        DateTimeFormatter  formatterLocalDate = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String ld1 = formatterLocalDate.format(localDate);

        String ld2 = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        System.out.println(" ld1 :"+ld1);
        System.out.println(" ld2 :"+ld2);

        LocalTime localTime = LocalTime.now();
        DateTimeFormatter formatterLocalTime = DateTimeFormatter.ofPattern("HH:mm:ss");
        String lt1 = formatterLocalTime.format(localTime);

        String lt2 = localTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));

        System.out.println(lt1);
        System.out.println(lt2);

        ZonedDateTime zonedDateTime = ZonedDateTime.now();
        DateTimeFormatter formatterZonedDateTime = 
                        DateTimeFormatter.ofPattern("E MMM yyyy HH:mm:ss.SSSZ");
        String zdt1 = formatterZonedDateTime.format(zonedDateTime);
        String zdt2 = ZonedDateTime.now()
                      .format(DateTimeFormatter.ofPattern("E MMM yyyy HH:mm:ss.SSSZ"));
        System.out.println("zdt1 :"+zdt1);
        System.out.println("zdt2 :"+zdt2);

        OffsetDateTime offsetDateTime = OffsetDateTime.now();
        DateTimeFormatter formatterOffsetDateTime = 
                          DateTimeFormatter.ofPattern("E MMM yyyy HH:mm:ss.SSSZ");
        String odt1 = formatterOffsetDateTime.format(offsetDateTime);

        String odt2 = OffsetDateTime.now()
                       .format(DateTimeFormatter.ofPattern("E MMM yyyy HH:mm:ss.SSSZ"));
        System.out.println("  odt1 :"+odt1);
        System.out.println("  odt2 :"+odt2);

        OffsetTime offsetTime = OffsetTime.now();
        DateTimeFormatter formatterOffsetTime = 
                 DateTimeFormatter.ofPattern("HH:mm:ss, Z");
        String ot1 = formatterOffsetTime.format(offsetTime);

        String ot2 = OffsetTime.now()
                    .format(DateTimeFormatter.ofPattern("HH:mm:ss,Z"));
        System.out.println("  ot1 :"+ot1);
        System.out.println(" ot2 :"+ot2);


    }
    
}
