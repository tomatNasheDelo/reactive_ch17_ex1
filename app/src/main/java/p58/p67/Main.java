package p58.p67;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

public class Main {
    

    public static void main(String[] args) {
           Date date = new Date();

         SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MMM-dd'T'HH:mm:ss a Z");
         System.out.println("  format: "+formatter.format(date));
            //formatter.setTimeZone(TimeZone.getTimeZone(zoneId))
       TimeZone t = TimeZone.getTimeZone("Asia/Ashkhabad");

                                  formatter.setTimeZone(t);
          
            SimpleDateFormat s =   new SimpleDateFormat("yyyy-MMM-dd'T'HH:mm:ss a Z");
            System.out.println(" format2 :"+s.format(date));
              TimeZone t2 = TimeZone.getTimeZone("Asia/Ashkhabad");
                         s.setTimeZone(t2);
               System.out.println(" after format2 :"+s.format(date));

         System.out.println("*******************************");

        // List<String> datetimes7 = DateTimes.localTimeToAllTimeZone7();

        // datetimes7.forEach(System.out::println);

          List<String> datetimes8 = DateTimes.localTimeToAllTimeZones8();
          datetimes8.forEach(System.out::println);
        
    }
}
