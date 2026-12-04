package com.java.springexceptions;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthorController {

    @GetMapping("/api/authors/{id}")
    public Map<String, Object> getAuthor(@PathVariable("id") long id) {
        if (id != 1) {
            throw new ResourceNotFoundException("Author " + id + " was not found.");
        }

        return Map.of("id", id, "name", "Mary Shelley");
    }
}
