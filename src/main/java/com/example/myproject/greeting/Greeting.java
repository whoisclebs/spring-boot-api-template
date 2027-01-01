package com.example.myproject.greeting;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
class Greeting {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    /** For JPA. */
    protected Greeting() {}

    Greeting(String name) {
        this.name = name;
    }

    Long id() {
        return id;
    }

    String message() {
        return "Hello, " + name + "!";
    }
}
