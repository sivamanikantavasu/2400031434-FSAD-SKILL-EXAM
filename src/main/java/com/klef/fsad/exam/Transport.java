package com.klef.fsad.exam;

import javax.persistence.Entity;
import javax.persistence.Id;
import java.time.LocalDate;

@Entity
public class Transport {

    @Id
    private Long transportId; // must be provided manually, not null

    private String name;
    private LocalDate date;
    private String status;

    // standard constructors, getters and setters
    public Transport() {}

    public Transport(Long transportId, String name, LocalDate date, String status) {
        this.transportId = transportId;
        this.name = name;
        this.date = date;
        this.status = status;
    }

    public Long getTransportId() {
        return transportId;
    }

    public void setTransportId(Long transportId) {
        this.transportId = transportId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
