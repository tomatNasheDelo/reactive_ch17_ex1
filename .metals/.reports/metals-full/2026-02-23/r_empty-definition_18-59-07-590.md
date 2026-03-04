error id: file://<WORKSPACE>/app/src/main/java/p58/p64/Main.java:java/lang/System#
file://<WORKSPACE>/app/src/main/java/p58/p64/Main.java
empty definition using pc, found symbol in pc: java/lang/System#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 270
uri: file://<WORKSPACE>/app/src/main/java/p58/p64/Main.java
text:
```scala
package p58.p64;

import java.util.Calendar;
import java.util.Date;

public class Main {



    public static void main(String[] args) {

        System.out.println("Before JDK 8:");

        Date date = new Date();

        System.out.println(" date :"+date);
        S@@ystem.out.println(" getTime  :"+date.getTime());
        
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        
    }
    
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/System#