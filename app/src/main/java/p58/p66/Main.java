package p58.p66;

import java.util.Collections;
import java.util.List;

import org.python.icu.util.TimeZone;

import p58.p66.DataTimes.OffsetType;

public class Main {

    public static void main(String[] args) {

     //   DataTimes d = new DataTimes();
        TimeZone tz = TimeZone.getDefault();
           OffsetType of = OffsetType.UTC;
           System.out.println(" TypeOffset :"+OffsetType.UTC);
           System.out.println(" TypeOffset :"+of);
           System.out.println("--------------------");
        
    

        System.out.println("  tz :"+tz.getDisplayName());

        List<String> timezones7 = DataTimes.fetchTimeZones7(DataTimes.OffsetType.UTC);
        List<String> timezones8 = DataTimes.fetchTimeZones8(DataTimes.OffsetType.UTC);

        Collections.sort(timezones7);
      //  Collections.sort(timezones8);
        timezones7.forEach(System.out::println);
     //   timezones8.forEach(System.out::println);
        
    }
    
}
