package ch15_modern.ex2;


import static ch15_modern.ex1.Functions.f;
import static ch15_modern.ex1.Functions.g;

import java.util.concurrent.ExecutionException;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;





public class ExecutorServiceExample {

    public static void main(String[] args) throws ExecutionException, InterruptedException {


        int x = 1337;
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        Future<Integer> y = executorService.submit(() -> f(x));
        Future<Integer> z = executorService.submit(() -> g(x));
        System.out.println("******1*******");
        System.out.println(" plus :"+y.get() + z.get());
         System.out.println("******2*******");


        executorService.shutdown();
        

    }
    
}
