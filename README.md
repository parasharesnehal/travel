# TravelEase Microservices Backend

TravelEase is a hotel and resort Reservation, Operations, and Guest Experience Management backend built with Spring Boot microservices.

## Architecture

```text
Postman/Client
     |
     v
API Gateway (8080) -- JWT Filter
     |
     v
 Eureka Server (8761) <---- service registration ---- all services
     |
     +--> auth-service (8081) --------> auth_db
     +--> property-service (8082) ----> property_db
     +--> reservation-service (8083) -> reservation_db
     +--> stay-service (8084) --------> stay_db
     +--> service-request-service(8085)-> service_request_db
     +--> billing-service (8086) -----> billing_db
```

## Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8+
- Postman

## MySQL schemas
Create:
- `auth_db`
- `property_db`
- `reservation_db`
- `stay_db`
- `service_request_db`
- `billing_db`

## Startup order
1. Start MySQL and create all schemas above.
2. Start `eureka-server` (`8761`).
3. Start `api-gateway` (`8080`).
4. Start microservices:
   - auth-service (`8081`)
   - property-service (`8082`)
   - reservation-service (`8083`)
   - stay-service (`8084`)
   - service-request-service (`8085`)
   - billing-service (`8086`)
5. Verify services in Eureka dashboard: http://localhost:8761
6. Import `postman/TravelEase.postman_collection.json` and execute in order.

## Swagger URLs
- http://localhost:8081/swagger-ui.html
- http://localhost:8082/swagger-ui.html
- http://localhost:8083/swagger-ui.html
- http://localhost:8084/swagger-ui.html
- http://localhost:8085/swagger-ui.html
- http://localhost:8086/swagger-ui.html

## End-to-end flow
Register → Login → Create Property → Create RoomType → Create Room → Check Availability → Create Reservation → Check In → Create Service Request → Update Service Request → Check Out → View Bill → Close Bill.

## Notes
- JWT secret is aligned between `auth-service` and `api-gateway`.
- All services use Eureka discovery and Feign for inter-service communication where needed.
