package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/transports")
public class TransportController {

    private final TransportService service;

    @Autowired
    public TransportController(TransportService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Transport> create(@RequestBody Transport transport) {
        try {
            Transport saved = service.addTransport(transport);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);
        } catch (IllegalArgumentException ex) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Optional<Transport> existing = service.getTransport(id);
        if (existing.isPresent()) {
            service.deleteTransport(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
