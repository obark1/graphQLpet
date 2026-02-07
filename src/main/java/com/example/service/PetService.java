package com.example.service;

import com.example.model.Dog;
import com.example.model.Person;
import com.example.model.Pet;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class PetService {

    private final EntityManager entityManager;

    public Pet getFavoritePet() {
        return new Dog("Fido", "1", true);
    }

    public Person getPerson(String ownerId) {
        List<Person> owners = List.of(new Person("1", "James", "Hansen"),
                        new Person("2", "John", "Doe"));

        return  owners.stream()
                .filter(e -> e.id().equals(ownerId))
                .findFirst()
                .orElseThrow();
    }



}
