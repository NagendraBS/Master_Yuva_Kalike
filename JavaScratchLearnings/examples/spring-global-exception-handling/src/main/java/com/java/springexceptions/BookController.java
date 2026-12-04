package com.java.springexceptions;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookController {

    @GetMapping("/api/books/{id}")
    public Map<String, Object> getBook(@PathVariable("id") long id) {
        if (id != 1) {
            throw new ResourceNotFoundException("Book " + id + " was not found.");
        }

        return Map.of("id", id, "title", "Frankenstein");
    }
}
