package p58.p65;

import java.util.Calendar;
import java.util.Date;

public class DateTimes {

    private DateTimes(){
        throw new AssertionError("Cannot be instantiated");
    }

    public static Date addOrSubstractYears(Date date, int year){

        if( date == null ){
            throw new IllegalArgumentException("Date cannot be null");
        }

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.YEAR, year);

        return calendar.getTime();
    }

    public static Date addOrSubstractHours(Date date, int hours){

        if(date == null){
            throw new IllegalArgumentException("Date cannot be null");
        }

        Calendar calendar = Calendar.getInstance();
    calendar.setTime(date);
    calendar.add(Calendar.HOUR_OF_DAY, hours);

    return calendar.getTime();


};



    
}
