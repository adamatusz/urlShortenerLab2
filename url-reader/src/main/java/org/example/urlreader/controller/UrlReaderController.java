package org.example.urlreader.controller;

import org.example.urlreader.model.Link;
import org.example.urlreader.repository.LinkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.Instant;

@RestController
public class UrlReaderController {

    @Autowired
    private LinkRepository repository;

    @GetMapping("/l/{shortCode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortCode) {
        return repository.findByShortCode(shortCode)
                .filter(link -> link.getExpiryDate().isAfter(Instant.now()))
                .map(link -> ResponseEntity.status(HttpStatus.FOUND)
                        .location(URI.create(link.getLongUrl()))
                        .<Void>build())
                .orElse(ResponseEntity.notFound().build());
    }
}
