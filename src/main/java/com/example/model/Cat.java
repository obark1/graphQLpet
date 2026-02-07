package com.example.model;

public record Cat(String name, String ownerId, Boolean doesMeow) implements Pet {
}
