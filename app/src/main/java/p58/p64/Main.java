package p58.p64;

import java.time.LocalDateTime;
import java.time.temporal.ChronoField;
import java.util.Calendar;
import java.util.Date;

public class Main {



    public static void main(String[] args) {

        System.out.println("Before JDK 8:");

        Date date = new Date();

        System.out.println(" date :"+date);
        System.out.println(" getTime  :"+date.getTime());
        System.out.println(" get  Date  :"+date.getDate());
        System.out.println(" get Year  :"+date.getYear());
        System.out.println(" get Hours  :"+date.getHours());
        //System.out.println(" get millis"+date.getMi);
        System.out.println("***********************");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        int yearC = calendar.get(Calendar.YEAR);
        int monthC = calendar.get(Calendar.MONTH);
        int weekC = calendar.get(Calendar.WEEK_OF_MONTH);
        int dayC = calendar.get(Calendar.DATE);
        int hourC = calendar.get(Calendar.HOUR_OF_DAY);
        int minuteC = calendar.get(Calendar.MINUTE);
        int secondC = calendar.get(Calendar.SECOND);
        int millisC = calendar.get(Calendar.MILLISECOND);
        System.out.println("yearC:"+yearC);
        System.out.println("Millisecond : "+ millisC);
        System.out.println("Second :"+secondC);


        System.out.println("Date: "+ date);
       
        System.out.println("Year: "+yearC+" Month: "+monthC 
            + " Week: "+weekC+" Days: "+dayC+" Hour: "+hourC 
            + " Minute: "+minuteC+" Second: "+secondC +" Millis: "+millisC
        );
          System.out.println("***********************2");
          System.out.println("\nStarting with JDK 8:");
          LocalDateTime ldt = LocalDateTime.now();
          int yearLDT = ldt.getYear();
          int monthLDT = ldt.getMonthValue();
          int dayLDT = ldt.getDayOfMonth();
          int hourLDT = ldt.getHour();
          int minuteLDT = ldt.getMinute();
          int secondLDT = ldt.getSecond();
          int nanoLDT = ldt.getNano();

          System.out.println("LocalDateTime: "+ldt);
          System.out.println("Year: "+yearLDT+" Month: "+monthLDT 
            +" Day: "+dayLDT+" Hour: "+hourLDT+" Minute: "+minuteLDT
            +" Second: "+secondLDT+" Nano: "+nanoLDT
          );
             System.out.println("***********************3");

             int yearLDT2 = ldt.get(ChronoField.YEAR);
             int monthLDT2 = ldt.get(ChronoField.MONTH_OF_YEAR);
             int dayLDT2 = ldt.get(ChronoField.DAY_OF_MONTH);
             int hourLDT2 = ldt.get(ChronoField.HOUR_OF_DAY);
             int minuteLDT2 = ldt.get(ChronoField.MINUTE_OF_HOUR);
             int secondLDT2 = ldt.get(ChronoField.SECOND_OF_MINUTE);
             int nanoLDT2 = ldt.get(ChronoField.NANO_OF_SECOND);

             System.out.println("yeaarLDT2:"+yearLDT2);
             System.out.println("minuteLDT2:"+minuteLDT2);

             System.out.println("Year: "+yearLDT2 + " Month: "+monthLDT2 
                + "Day: "+dayLDT2 + " Hour: "+hourLDT2+" Minute: "+minuteLDT2 
                +" Second: "+secondLDT2+" Nano: "+nanoLDT2
             );

    }
    
}
