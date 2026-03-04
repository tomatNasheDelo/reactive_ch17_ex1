package ch15_modern.ex3;

import java.util.function.IntConsumer;

import ch15_modern.ex1.Functions;



public class CallbackStyleExample {


    public static void main(String[] args) {

        int x = 4;
        int q = 2;

        Result result = new Result();

        f(x, (int y) -> {
            result.left = y;
           // System.out.println(" one :"+result.left + result.right);
            System.out.println(" result left :"+result.left + " result right :"+result.right);
        });

        g(x, (int z) ->{
            result.right = z;
            System.out.println(" result left :"+result.left + " result right :"+result.right+" | "+(result.left + result.right));
        });


        
    }

    private static class Result{
        private int left;
        private int right;
    }

    private static void f(int x, IntConsumer dealWithResult){
        dealWithResult.accept(Functions.f(x));
    }

    private static void g(int x, IntConsumer dealWithResult){
        dealWithResult.accept(Functions.g(x));
    }
    //      public static int f(int x){
    //     return x * 2;
    // }

    // public static int g(int x){
    //     return x + 1;
    // }
    
}
