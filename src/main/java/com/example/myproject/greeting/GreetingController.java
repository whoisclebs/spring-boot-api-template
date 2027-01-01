package com.example.myproject.greeting;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.net.URI;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/greetings")
class GreetingController {
    record GreetingRequest(@NotBlank @Size(max = 100) String name) {}

    record GreetingResponse(Long id, String message) {
        static GreetingResponse of(Greeting greeting) {
            return new GreetingResponse(greeting.id(), greeting.message());
        }
    }

    private final GreetingRepository greetings;

    GreetingController(GreetingRepository greetings) {
        this.greetings = greetings;
    }

    @PostMapping
    ResponseEntity<GreetingResponse> create(@Valid @RequestBody GreetingRequest request) {
        var greeting = greetings.save(new Greeting(request.name().strip()));
        return ResponseEntity.created(URI.create("/greetings/" + greeting.id())).body(GreetingResponse.of(greeting));
    }

    @GetMapping("/{id}")
    GreetingResponse find(@PathVariable Long id) {
        return greetings
                .findById(id)
                .map(GreetingResponse::of)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
