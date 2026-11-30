# Ecosistema de microservicios Fintech

Trabajo final de la diplomatura. Un ecosistema de microservicios con Spring Boot y Spring Cloud para gestionar clientes y sus cuentas bancarias.

## Arquitectura

| Proyecto | Función | Puerto |
|---|---|---|
| `config-server` | Entrega la configuración a los servicios desde un repo Git remoto | 8888 |
| `eureka-server` | Registro de servicios (service discovery) | 8761 |
| `product-service` | Gestiona las cuentas bancarias (ahorro y corriente) | 8082 |
| `customer-service` | Gestiona los clientes y consulta sus cuentas | 8081 |

```
cliente → customer-service ──(Feign)──► product-service
               │                              │
               └──── se registran en ─────► eureka-server
        ambos leen su configuración de ─► config-server ─► repo Git de configuración
```

`customer-service` llama a `product-service` con **Feign** usando el nombre lógico `product-service`, que **Eureka** resuelve a una instancia concreta. No hay URLs hardcodeadas.

- El código del `config-server` y los archivos `.yml` de configuración están en el repo de configuración: https://github.com/Lu20-08/TrabajoFinalUTN
- Cada servicio usa su propia base de datos **H2 en memoria**. Los datos se pierden al reiniciar.

## Tecnologías

Java 21, Spring Boot 4.1.2, Spring Cloud 2025.1.4, Spring Data JPA, H2, OpenFeign, Eureka y Lombok.

## Orden de arranque

1. `config-server` (repo de configuración)
2. `eureka-server`
3. `product-service`
4. `customer-service`

Después de arrancar, Feign puede tardar hasta un minuto en encontrar a `product-service`. Si aparece un `503`, esperá y reintentá.

Para verificar, abrí `http://localhost:8761`: tienen que aparecer `CUSTOMER-SERVICE` y `PRODUCT-SERVICE`.

## Endpoints

### product-service (puerto 8082)

| Método y ruta | Descripción | Respuestas |
|---|---|---|
| `POST /products` | Crea una cuenta para un cliente | `201`, `400` |
| `GET /products/customer/{customerId}` | Lista las cuentas de un cliente | `200` (lista vacía si no tiene) |

Ejemplo de body para `POST /products`:

```json
{ "customerId": 1, "type": "AHORRO", "initialBalance": 500 }
```

`type` puede ser `AHORRO` o `CORRIENTE`.

### customer-service (puerto 8081)

| Método y ruta | Descripción | Respuestas |
|---|---|---|
| `GET /customers` | Lista clientes (filtro opcional `?surname=`) | `200` |
| `GET /customers/{id}` | Busca un cliente por id | `200`, `404` |
| `POST /customers` | Crea un cliente | `201`, `409` (DNI repetido) |
| `PUT /customers/{id}` | Actualiza un cliente | `200`, `404`, `409` |
| `GET /customers/{id}/products` | Cuentas del cliente (llama a product-service con Feign) | `200`, `404`, `503` |

Ejemplo de body para `POST /customers`:

```json
{ "name": "Ana", "surname": "Perez", "dni": "12345678", "phoneNumber": "1122334455", "mailAddress": "ana@mail.com" }
```

## Estructura de cada servicio

```
Controladores/   recibe las peticiones HTTP
Servicios/       lógica de negocio
Repositorios/    acceso a datos (Spring Data JPA)
Entidades/       entidades del dominio
DTO/             objetos de entrada y salida de la API
Mappers/         conversión entre entidades y DTOs
Excepciones/     excepciones propias y manejo global de errores
Feign/           cliente Feign (solo customer-service)
```

Los controllers nunca devuelven entidades, siempre DTOs.

## Cómo probar la integración completa

1. `POST http://localhost:8081/customers` para crear un cliente.
2. `POST http://localhost:8082/products` para crearle una cuenta, usando el `id` del cliente como `customerId`.
3. `GET http://localhost:8081/customers/1/products` devuelve la cuenta creada. La petición entra por customer-service, Eureka resuelve product-service y Feign hace la llamada.

## Limitaciones conocidas

- `product-service` no verifica que el `customerId` exista en `customer-service`.
- Al usar H2 en memoria, los datos no persisten entre reinicios.
