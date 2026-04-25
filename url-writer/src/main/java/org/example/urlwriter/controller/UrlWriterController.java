package org.example.urlwriter.controller;

import org.example.urlwriter.model.Link;
import org.example.urlwriter.repository.LinkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;

@RestController
public class UrlWriterController {

    @Autowired
    private LinkRepository repository;

    @PostMapping("/shorten")
    public String shorten(@RequestBody Map<String, String> request) {
        Link link = new Link();
        link.setLongUrl(request.get("longUrl"));
        // TTL na 24 godziny, ze względu na przesunięcie czasowe
        link.setExpiryDate(Instant.now().plus(Duration.ofHours(24)));

        // Baza nadaje ID
        link = repository.save(link);

        // Base62 na podstawie ID
        String code = encode(link.getId());
        link.setShortCode(code);

        // Aktualizacja rekordu o wygenerowany kod
        repository.save(link);

        return code;
    }

    private String encode(long id) {
        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder sb = new StringBuilder();
        while (id > 0) {
            sb.insert(0, chars.charAt((int) (id % 62)));
            id /= 62;
        }
        return sb.toString();
    }
}
