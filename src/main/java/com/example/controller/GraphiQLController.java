package com.example.controller;

import com.example.model.Dog;
import com.example.model.Pet;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class GraphiQLController {
    private final PetController petController;

    @GetMapping("/graphiql")
    public String graphiql() {
        return "forward:/graphiql.html";
    }

    @PostMapping("/graphql-ws")
    public String graphqlws() {
        return "forward:/graphql";
    }

    @GetMapping("/notify")
    public ResponseEntity<String> notifier() {
        petController.notifier(new Dog("Fido", "James", true));
        return ResponseEntity.ok().build();
    }
}
