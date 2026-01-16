# GreenRide – Distributed Web Application

Η εφαρμογή **GreenRide** είναι μια διαδικτυακή πλατφόρμα κρατήσεων διαδρομών (ridesharing),
υλοποιημένη σε περιβάλλον **Spring Boot**, η οποία λειτουργεί ως κόμβος σε κατανεμημένο οικοσύστημα υπηρεσιών.

Η εφαρμογή υποστηρίζει τόσο **Web UI (MVC)** όσο και **REST API**, με μηχανισμούς ασφάλειας,
τεκμηρίωση μέσω Swagger και ενσωμάτωση εξωτερικής υπηρεσίας (Weather API).

---

## Τεχνολογίες
- Java 23
- Spring Boot
- Spring MVC & Thymeleaf
- Spring Data JPA & Hibernate
- H2 In-Memory Database
- Spring Security
- JWT (για REST API)
- Swagger / OpenAPI (springdoc-openapi)
- REST client για εξωτερική υπηρεσία (Weather – mock fallback)

---

## ▶Εκτέλεση εφαρμογής

### Προαπαιτούμενα
- Java JDK 17+ 
- Maven
- IntelliJ IDEA (ή άλλο IDE)

### Βήματα
1. Clone το repository
2. Άνοιξε το project στο IntelliJ
3. Εκτέλεσε την κλάση: GreenrideApplication.java
4. Η εφαρμογή τρέχει στο: GreenrideApplication.java
5.
---

## Ρόλοι χρηστών
Η εφαρμογή υποστηρίζει ρόλους χρηστών:

- **Driver**: δημιουργεί διαδρομές
- **Passenger**: κάνει κρατήσεις σε διαδρομές

Demo χρήστες (μέσω DataInitializer):
- `driver1 / password`
- `passenger1 / password`

---

## Web UI (MVC)
Βασικές σελίδες:
- `/rides` – λίστα διαθέσιμων διαδρομών
- `/rides/new` – δημιουργία νέας διαδρομής
- `/bookings/my` – οι κρατήσεις του χρήστη

Η αυθεντικοποίηση στο UI γίνεται με **stateful login (cookies)** μέσω Spring Security.

---

## REST API
Το REST API εκτίθεται σε JSON μορφή και μπορεί να καταναλωθεί από τρίτα συστήματα.

### Swagger UI
Διαθέσιμο στο:
http://localhost:8080/swagger-ui/index.html


### Ενδεικτικά endpoints
- `POST /api/auth/login` – login και απόκτηση JWT token
- `GET /api/rides` – λίστα διαδρομών
- `GET /api/rides/{id}` – λεπτομέρειες διαδρομής
- `POST /api/rides` – δημιουργία διαδρομής (API)
- `GET /api/weather/{city}` – καιρικά δεδομένα (external service)

---

## Ασφάλεια
- **UI**: Cookie-based authentication (Spring Security)
- **REST API**: Stateless authentication με **JWT**
- Διαχωρισμός ρόλων και προστασία endpoints

---

## Εξωτερική Υπηρεσία (Weather API)
Η εφαρμογή καταναλώνει εξωτερική υπηρεσία καιρού μέσω REST client.

Για λόγους αξιοπιστίας και ανεξαρτησίας από API keys:
- Υλοποιήθηκε **mock fallback**
- Αν δεν υπάρχει API key, το endpoint επιστρέφει σταθερά δεδομένα (π.χ. θερμοκρασία)

Παράδειγμα: GET /api/weather/athens


---

## Βάση Δεδομένων
- H2 In-Memory Database
- JPA/Hibernate
- Αυτόματη δημιουργία schema

H2 Console: http://localhost:8080/h2-console


---




