package сh17_modern.ex1;

import java.util.concurrent.Flow.Subscriber;
import java.util.concurrent.Flow.Subscription;

public class TempSubscriber implements Subscriber<TempInfo>{


    private Subscription subscription;

    public void onSubscribe(Subscription subscription){
        this.subscription = subscription;
        subscription.request( 1 );
}

   public void onNext(TempInfo tempInfo){
    System.out.println(tempInfo);
    subscription.request(1);
   }

   public void onError(Throwable t ){
    System.out.println(t.getMessage());
   }

   public void onComplete(){
    System.out.println("Done!");
   }







    

}
    

