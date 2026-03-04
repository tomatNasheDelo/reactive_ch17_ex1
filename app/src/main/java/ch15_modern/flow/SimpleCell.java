package ch15_modern.flow;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Flow.Publisher;
import java.util.concurrent.Flow.Subscriber;
import java.util.concurrent.Flow.Subscription;
import java.util.function.Consumer;

public class SimpleCell  implements Publisher<Integer>, Subscriber<Integer>{

    private int value = 0;
    private String name;
    private List<Subscriber<? super Integer>> subscribers = new ArrayList<>();


    public static void main(String[] args) {

        SimpleCell c3 = new SimpleCell("C3");
        SimpleCell c2 = new SimpleCell("C2");
        SimpleCell c1 = new SimpleCell("C1");

        c1.subscribe(c3);
        c1.onNext(10);
      //  c2.subscribe(c3);
        c2.onNext(20);
      //  c1.subscribe(c2);

        

    }

    public SimpleCell(String name){
        this.name = name;
    }

    public void subscribe(Subscriber<? super Integer> subscriber){
        subscribers.add(subscriber);
    }

    public void subscribe(Consumer<? super Integer> onNext){
        subscribers.add(new Subscriber<>(){

            public void onComplete(){}
            public void onError(Throwable t){
                t.printStackTrace();
            }

            public void onNext(Integer val){
                onNext.accept(val);
            }

            public void onSubscribe(Subscription s){}
            
        });
    }

    private void notifyAllSubscribers(){
        subscribers.forEach(subscriber -> subscriber.onNext(value));
    }

    public void onNext(Integer newValue){
        value = newValue;
        System.out.println(name+ ":"+value);
        notifyAllSubscribers();
    }

    public void onComplete(){}

    public void onError(Throwable t){
        t.printStackTrace();
    }

    public void onSubscribe(Subscription s){}
    
}
