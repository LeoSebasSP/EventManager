# EventManager

Plataforma de venta de entradas para eventos, construida como seis microservicios en Java 21.
Cinco con Spring Boot y uno con Quarkus, sobre el mismo dominio, para poder comparar los dos
runtimes con el mismo problema delante.

## Arquitectura

```
                       ┌──────────────────┐
                       │ discovery-service│  Eureka :8761
                       └────────▲─────────┘
                                │ registro
        ┌───────────────────────┼───────────────────────┐
        │                       │                       │
   ┌────┴─────┐          ┌──────┴───────┐        ┌──────┴───────┐
   │   auth   │          │   catalog    │        │   booking    │
   │  :8081   │          │    :8082     │◄───────│    :8083     │
   │ JPA + PG │          │WebFlux+Mongo │ Feign  │ Hexagonal+PG │
   └────▲─────┘          └──────────────┘        └──────┬───────┘
        │ JWKS                                          │ RestClient
        │                                        ┌──────▼───────┐
        │                                        │ notification │
        │                                        │    :8084     │
        │                                        │Quarkus+Mongo │
        │                                        └──────────────┘
        │
   ┌────┴──────────────────────────────────────────────────────┐
   │                      api-gateway :8080                    │
   │  enrutado lb:// · valida JWT · Resilience4j · Swagger UI   │
   └────────────────────────────▲──────────────────────────────┘
                                │
                             cliente
```
