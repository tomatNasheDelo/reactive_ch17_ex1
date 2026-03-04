package ch15_modern.ex4;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorServiceExample {



    public static void main(String[] args) {

        
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1);

        work1();

       scheduledExecutorService.schedule(ScheduledExecutorServiceExample::work2, 10, TimeUnit.SECONDS);

      scheduledExecutorService.shutdown();

        
        
    }

    public static void work1(){

        System.out.println("Hello from Works1!");
    }


    public static void work2(){

        System.out.println("hello from Works2!");
    }
    
}
