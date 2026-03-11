# Spring Boot Transport Management Application

A Spring Boot REST API application for managing transport entities with POST and DELETE operations using JPA and H2 in-memory database.

## Overview

This project implements a minimal yet complete transport management system with the following features:
- Add new transport records via REST API
- Delete transport records by ID
- Persistent storage using H2 in-memory database
- JPA/Hibernate for object-relational mapping


## Prerequisites

- **Java 17+** (Project uses Java 21)
- **Maven 3.6+**
- **Internet connection** (for Maven dependencies)

## Technology Stack

- **Spring Boot 2.7.13**
- **Spring Data JPA**
- **Hibernate 5.6.15**
- **H2 Database (in-memory)**
- **Apache Tomcat 9.0.76**

## Building the Project

Navigate to the project directory and build:

```bash
cd springboot-transport
mvn clean package
