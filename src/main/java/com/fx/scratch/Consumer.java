package com.fx.scratch;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Consumer {
    private final GreetingService greetingService;

    public Consumer(@Qualifier("formal") GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    public String sayHello(String name) {
        return greetingService.greet(name);
    }
}
