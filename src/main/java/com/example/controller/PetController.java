package com.example.controller;

import com.example.model.Cat;
import com.example.model.Dog;
import com.example.model.Person;
import com.example.model.Pet;
import com.example.service.PetService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.graphql.data.method.annotation.SubscriptionMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

@Controller
@RequiredArgsConstructor
@Slf4j
public class PetController {
    // Sink to broadcast events to all subscribers
    private final Sinks.Many<String> petCreatedSink =
            Sinks.many().multicast().onBackpressureBuffer();

    PetService petService;

    @QueryMapping
    Pet favoritePet() {
        return petService.getFavoritePet();
    }

    @SchemaMapping
    Person owner(Dog dog) {
        return petService.getPerson(dog.ownerId());
    }

    @SchemaMapping
    Person owner(Cat cat) {
        return petService.getPerson(cat.ownerId());
    }

    @SubscriptionMapping
    public Flux<String> hello() {
        return petCreatedSink.asFlux()
                .doOnSubscribe(s -> log.info("New subscriber connected"))
                .doOnCancel(() -> log.info("Subscriber cancelled"))
                .doOnNext(msg -> log.info("Sending to subscriber: {}", msg));
    }

    public void notifier(Pet pet) {
        log.info("Broadcasting pet created: {}", pet.name());
        petCreatedSink.tryEmitNext(pet.name());
    }
}
