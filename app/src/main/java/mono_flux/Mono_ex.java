package mono_flux;

import java.util.List;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class Mono_ex {



    public static void main(String[] args) {
        
        Flux<Integer> intFlux = Flux.just(1,2,3);
        Flux<Integer> intFluxRange = Flux.range(1, 10);
        Flux<String> stringFlux = Flux.fromIterable(List.of("foo", "bar"));
        Flux<String> anotherStringFlux = Flux.fromArray(new String[]{"foo", "bar"});


        Mono<Integer> emptyMono = Mono.empty();
        Mono<Integer> intMono = Mono.just(1);

        intFlux.map(i -> i * 2).subscribe(System.out::println);
        System.out.println();
        intFluxRange.subscribe(System.out::print);
        System.out.println();
        stringFlux.subscribe(n -> System.out.print(" "+n+" "));
        System.out.println(" \nintMono :"+intMono.cache());
          intMono.subscribe(System.out::print);
    }
    
}
