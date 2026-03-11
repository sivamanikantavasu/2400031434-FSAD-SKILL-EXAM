package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TransportService {

    private final TransportRepository repository;

    @Autowired
    public TransportService(TransportRepository repository) {
        this.repository = repository;
    }

    public Transport addTransport(Transport transport) {
        if (transport.getTransportId() == null) {
            throw new IllegalArgumentException("Transport ID must not be null");
        }
        return repository.save(transport);
    }

    public void deleteTransport(Long id) {
        repository.deleteById(id);
    }

    public Optional<Transport> getTransport(Long id) {
        return repository.findById(id);
    }
}
