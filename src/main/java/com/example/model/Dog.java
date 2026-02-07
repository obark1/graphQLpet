package com.example.model;

public record Dog(String name, String ownerId, Boolean doesBark) implements Pet {
}
