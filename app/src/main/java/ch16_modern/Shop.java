package ch16_modern;

import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;

import static  ch16_modern.Util.delay;
import static  ch16_modern.Util.format;

public class Shop {


    private final String name;
    private final Random random;

    public Shop(String name){
        this.name = name;
        random = new Random(name.charAt(0)*name.charAt(1)*name.charAt(2));
    }


    public String getPrice(String product){
        double price = calculatePrice(product);
        Discount.Code code = Discount.Code.values()[random.nextInt(Discount.Code.values().length)];
        return name + ":"+ price + ":" + code;
    }

    public Future<Double> getPriceAsync(String product){
        CompletableFuture<Double> futurePrice = new CompletableFuture<>();

        new Thread( () ->{
            double price = calculatePrice(product);
            futurePrice.complete(price);
        }).start();
        return futurePrice;
    }

    public double calculatePrice(String product){
        delay();
        return format(random.nextDouble() * product.charAt(0)+ product.charAt(1));
    }

    public String getName(){
        return name;
    }
    
}
