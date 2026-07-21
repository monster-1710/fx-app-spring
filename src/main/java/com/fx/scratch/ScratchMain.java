package com.fx.scratch;

public class ScratchMain {
    public static void main(String[] args) {
        GreetingService formalGreetingService = new FormalGreetingService();
        GreetingService friendlyGreetingService = new FriendlyGreetingService();

        Consumer formalConsumer = new Consumer(formalGreetingService);
        Consumer friendlyConsumer = new Consumer(friendlyGreetingService);

        System.out.println(formalConsumer.sayHello("Alice"));
        System.out.println(friendlyConsumer.sayHello("Bob"));
    }
}
