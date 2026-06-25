# GeoTracker API

Backend em .NET 8 com Clean Architecture para o app Android GeoTracker.

## Estrutura

```text
GeoTracker.sln
src/
  GeoTracker.Api
  GeoTracker.Application
  GeoTracker.Domain
  GeoTracker.Infrastructure
tests/
  GeoTracker.UnitTests
  GeoTracker.IntegrationTests
```

## Stack

- .NET 8
- MongoDB
- JWT Authentication
- Swagger/OpenAPI
- FluentValidation
- Serilog
- Docker

## Endpoints MVP

- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/users`
- `GET /api/users/{id}`
- `POST /api/locations`
- `GET /api/locations/me`
- `GET /api/locations/user/{userId}`

No envio de localização, o `userId` vem do JWT (`sub`) e não do body.

## MongoDB

Localizações são salvas em formato GeoJSON:

```json
{
  "userId": "...",
  "position": {
    "type": "Point",
    "coordinates": [-60.0123, -3.1034]
  },
  "timestamp": "2026-06-22T18:00:00Z"
}
```

Índices criados na inicialização:

- `2dsphere` em `Location.Position`
- `UserId + Timestamp` para consultas por usuário ordenadas por tempo
- índice único em `User.Email`

## Execução

```bash
docker compose up --build
```

Swagger:

```text
http://localhost:8080/swagger
```

## Observação arquitetural

MVVM foi aplicado no app Android, onde o padrão é apropriado. No backend foi usada Clean Architecture para separar domínio, casos de uso, infraestrutura e entrada HTTP.
