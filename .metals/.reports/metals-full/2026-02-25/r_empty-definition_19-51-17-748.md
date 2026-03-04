error id: file://<WORKSPACE>/app/src/main/java/p58/p67/Main.java:java/io/PrintStream#println(+8).
file://<WORKSPACE>/app/src/main/java/p58/p67/Main.java
empty definition using pc, found symbol in pc: java/io/PrintStream#println(+8).
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 573
uri: file://<WORKSPACE>/app/src/main/java/p58/p67/Main.java
text:
```scala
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
            TimeZone.getTimeZone();

            formatter.setTimeZone("Asia/Ashkhabad");

         System.out.printl@@n("*******************************");

        List<String> datetimes7 = DateTimes.localTimeToAllTimeZone7();

        datetimes7.forEach(System.out::println);
        
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/io/PrintStream#println(+8).