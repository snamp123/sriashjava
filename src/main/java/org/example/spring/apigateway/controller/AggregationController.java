package org.example.spring.apigateway.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping("/aggregate")
public class AggregationController {

    @Autowired
    private WebClient.Builder webClientBuilder;

    @GetMapping
    public Mono<Map<String, Object>> aggregateResponses() {
        WebClient webClient = webClientBuilder.build();

        Mono<String> serviceA = webClient.get()
                .uri("http://service-a/api/data")
                .retrieve().bodyToMono(String.class);

        Mono<String> serviceB = webClient.get()
                .uri("http://service-b/api/info")
                .retrieve().bodyToMono(String.class);

        Mono<String> serviceC = webClient.get()
                .uri("http://service-c/api/status")
                .retrieve().bodyToMono(String.class);

        return Mono.zip(serviceA, serviceB, serviceC)
                .map(tuple -> {
                    Map<String, Object> result = new HashMap<>();
                    result.put("serviceA", tuple.getT1());
                    result.put("serviceB", tuple.getT2());
                    result.put("serviceC", tuple.getT3());
                    return result;
                });
    }
}

