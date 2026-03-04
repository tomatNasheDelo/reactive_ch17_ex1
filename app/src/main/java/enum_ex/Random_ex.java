package enum_ex;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Random;

public class Random_ex {

    private static final DecimalFormat formatter = new DecimalFormat("#.##", new DecimalFormatSymbols(Locale.US));

    public static void main(String[] args) {
        
        Random random ;
        String s = "String";

        random = new Random(s.charAt(0)* s.charAt(1) * s.charAt(2));
        System.out.println(" random :"+(random.nextDouble()*s.charAt(0)+s.charAt(1)));
        //stem.out.println("  + :"+(10.11*S));

        System.out.println("*********************");

        System.out.println(" s.charAt(0) :"+s.charAt(0));
        System.out.println(" s.charAt(1) :"+s.charAt(1));

        System.out.println("  random :"+random.toString());
        System.out.println(" format2: "+format2(10));
    }

    public static double format2(double number){
        synchronized(formatter){
            return new Double(formatter.format(number));
        }
    }
    
}
