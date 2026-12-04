package com.reactive.ReactiveProject;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuple2;
import reactor.util.function.Tuple3;

import java.time.Duration;
import java.util.function.Consumer;

@SpringBootTest
class ReactiveProjectApplicationTests {


    @Test
    void workingWithMono(){

        System.out.println("Testing");

        Mono<String> errorMono = Mono.error(new RuntimeException("Error !"));

//         Mono --> publisher that have 0 or 1 Element.
//         Created Mono

//        Mono<String>  m1 = Mono
//                .just("Iam Mono Data")
//                .log()
//                .then(errorMono);


        // Consume the Mono By Subscribing
//        m1.subscribe(data -> {
//            System.out.println("Data is  : " + data);
//        });

//        m1.subscribe(System.out::println);


        System.out.println("-------------------------------------------------");

            Mono<String> m1 = Mono.just("Iam Mono 1");
            Mono<String> m2 = Mono.just("Subscribe to Mono 1");
            Mono<String> m3 = Mono.just("12345");


        // zipMono
        Mono<Tuple3<String, String, String>> combinedMono = Mono.zip(m1, m2, m3);

            combinedMono.subscribe(data -> {
                System.out.println(data.getT1());
                System.out.println(data.getT2());
                System.out.println(data.getT3());

            });
                            //OR
//            combinedMono.subscribe(System.out::println);

        System.out.println("-------------------------------------------------");


        //   zipWithMono
//        Mono<Tuple2<String, String>> zipWithMono = m1.zipWith(m2);
//
//        zipWithMono.subscribe( data -> {
//            System.out.println(data.getT1());
//            System.out.println(data.getT2());
//        });

        System.out.println("-------------------------------------------------");
        // Map()

//        Mono<String> resultMapMono = m1.map(value -> value.toUpperCase());
//        resultMapMono.subscribe(System.out::println);

        System.out.println("-------------------------------------------------");

        // FlatMap()
//        Mono<String[]> resultFlatExample = m1.flatMap(valueM1 -> Mono.just(valueM1.split(" ")));
//        resultFlatExample.subscribe(data -> {
//            for (String s : data) {
//                System.out.println(s);
//            }
//        });

        System.out.println("-------------------------------------------------");


        // concatWith()
//        Flux<String> stringFlux = m1.concatWith(m2)
//                .log();
////                .delayElements(Duration.ofMillis(3000));
//        stringFlux.subscribe(System.out::println);

    }


    @Test
    public void testMono() {
        Mono<?> monoString = Mono.just("javatechie")
                .then(Mono.error(new RuntimeException("Exception occured")))
                .log();

        monoString.subscribe(System.out::println, (e) -> System.out.println(e.getMessage()));
    }

        @Test
        public void testFlux() {
            Flux<String> fluxString = Flux.just("Spring", "Spring Boot", "Hibernate", "microservice")
                    .concatWithValues("AWS")
                    .concatWith(Flux.error(new RuntimeException("Exception Occured in Flux")))
                    .log();

            fluxString.subscribe(System.out::println);
        }




}
