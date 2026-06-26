# CEZ Recruitment Task

Prosta aplikacja REST API napisana w Java 17 i Spring Boot.

Aplikacja umożliwia zarządzanie pacjentami oraz ich receptami. Dane przechowywane są w pamięci aplikacji w kolekcjach `Map`, bez użycia bazy danych.

## Technologie

- Java 17
- Spring Boot
- Maven
- Spring Web
- Bean Validation
- Lombok
- Swagger / OpenAPI

## Uruchomienie

Wymagania:

- Java 17
- Maven

Uruchomienie aplikacji:

```bash
mvn spring-boot:run
```

Aplikacja działa pod adresem:

```text
http://localhost:8080
```

Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

## Endpointy

### Patients

| Method | Endpoint | Description |
|---|---|---|
| POST | `/patients` | Add patient |
| GET | `/patients` | Get all patients |
| GET | `/patients/{pesel}` | Get patient by PESEL |
| DELETE | `/patients/{pesel}` | Delete patient |

### Prescriptions

| Method | Endpoint | Description |
|---|---|---|
| POST | `/patients/{pesel}/prescriptions` | Add prescription for patient |
| GET | `/patients/{pesel}/prescriptions` | Get patient prescriptions |
| DELETE | `/patients/{pesel}/prescriptions/{id}` | Delete prescription |

## Przykładowe requesty

### Add patient

```http
POST http://localhost:8080/patients
Content-Type: application/json

{
  "pesel": "12345678901",
  "firstName": "Kamil",
  "lastName": "Kowalski"
}
```

### Get all patients

```http
GET http://localhost:8080/patients
```

### Get patient by PESEL

```http
GET http://localhost:8080/patients/12345678901
```

### Add prescription

```http
POST http://localhost:8080/patients/12345678901/prescriptions
Content-Type: application/json

{
  "medicineName": "APAP",
  "dose": "500 mg"
}
```

### Get patient prescriptions

```http
GET http://localhost:8080/patients/12345678901/prescriptions
```

### Delete prescription

```http
DELETE http://localhost:8080/patients/12345678901/prescriptions/{id}
```

### Delete patient

```http
DELETE http://localhost:8080/patients/12345678901
```

## Walidacja i obsługa błędów

Aplikacja waliduje dane wejściowe:

- PESEL musi zawierać dokładnie 11 cyfr
- imię i nazwisko nie mogą być puste
- nazwa leku nie może być pusta
- dawka nie może być pusta

Obsługiwane błędy:

| Status | Description |
|---|---|
| 400 BAD REQUEST | Invalid request data |
| 404 NOT FOUND | Patient or prescription not found |
| 409 CONFLICT | Patient with given PESEL already exists |

## Przechowywanie danych

Aplikacja nie korzysta z bazy danych. Dane są przechowywane w pamięci aplikacji:

```java
Map<String, Patient>
Map<UUID, Prescription>
```

Po restarcie aplikacji dane zostają utracone.

## Autor

Kacper Ciepieńka
