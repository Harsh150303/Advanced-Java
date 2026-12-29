package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

@RestController
public class DemoController {

    @Autowired
    private WebClient webClient;

    @GetMapping("/call")
    public String callApi() {

        webClient.get()
                .uri("http://localhost:8080/hello")
                .retrieve()
                .bodyToMono(String.class)
                .subscribe(response ->
                        System.out.println("Response = " + response));

        System.out.println("After API Call");

        return "Request Sent";
    }

}
