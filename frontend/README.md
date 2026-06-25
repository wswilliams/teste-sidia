# GeoTracker Frontend

Frontend Angular 20 standalone para análise espacial e temporal de localizações.

## Stack

- Angular 20 com Standalone Components
- Signals para estado local
- RxJS para fluxos assíncronos
- Angular Material
- Leaflet
- Leaflet.heat
- Chart.js
- Docker + Nginx

## Estrutura

```text
src/
  app/
  core/
    auth/
    interceptors/
    guards/
    services/
  shared/
    models/
    components/
    pipes/
  features/
    auth/
    users/
    locations/
    dashboard/
  layouts/
  app.routes.ts
```

## Telas

- Login com JWT
- Dashboard executivo com cards e gráfico temporal
- Usuários com busca, paginação e ordenação
- Histórico do usuário com mapa, rota, heatmap, timeline, gráfico e tabela

## Execução local

```bash
npm install
npm start
```

URL:

```text
http://localhost:4200
```

## Docker

```bash
docker build -t geotracker-frontend .
docker run --rm -p 4200:80 geotracker-frontend
```
