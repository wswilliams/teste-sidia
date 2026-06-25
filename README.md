# Teste Sidia

Este projeto foi desenvolvido como parte de uma avaliação técnica proposta pelo Instituto Sidia, com o objetivo de demonstrar conhecimentos em arquitetura de software, desenvolvimento mobile, desenvolvimento web, integração de sistemas, boas práticas de engenharia de software e organização de projetos em múltiplas camadas.

## Arquitetura Mobile

Projeto Android em Kotlin estruturado com MVVM, Clean Architecture leve e módulos por responsabilidade.

```text
app/
core/
  network/
  database/
  location/
  security/
  utils/
feature_auth/
feature_location/
feature_users/
feature_dashboard/
```

## Responsabilidades

- `app`: ponto de entrada, DI manual, navegação e tema.
- `core:network`: Retrofit, OkHttp e interceptors.
- `core:database`: Room, DAOs e entidades locais.
- `core:location`: stream de localização, filtro e configuração de GPS.
- `core:security`: gerenciamento centralizado de token/JWT/storage.
- `core:utils`: `Result`, constantes e extensões compartilhadas.
- `feature_auth`: login com `presentation`, `domain` e `data`.
- `feature_location`: rastreamento, rate limit interno e offline first.
- `feature_users`: consumo de usuários para a área web/API.
- `feature_dashboard`: tela visual com cards e placeholder de mapa.

## Fluxo principal

```text
GPS -> LocationProvider
    -> LocationFilter
    -> LocationViewModel
    -> SendLocationUseCase
    -> LocationRepository
    -> API + Room
```

## Diferenciais implementados

- Stream reativo de localização com `Flow<LocationSnapshot>`.
- Persistência local com Room antes da sincronização remota.
- Rate limit interno de envio: no máximo 1 request a cada 10 segundos.
- Tratamento padronizado com `sealed class Result`.
- Token isolado em `TokenManager`, sem espalhar JWT pelas features.
- Features separadas por `presentation`, `domain` e `data`.

## App Mobile — Build e execução

### Pré-requisitos

| Ferramenta | Versão mínima |
|---|---|
| Android Studio | Hedgehog (2023.1.1) ou superior |
| JDK | 17 |
| Android SDK | API 35 (compileSdk) / API 26 (minSdk) |
| Gradle | Wrapper incluso no projeto (`./gradlew`) |

### Configurar a URL da API

Antes de buildar, abra o arquivo abaixo e ajuste a URL conforme o ambiente:

```
core/utils/src/main/java/com/sidia/tracker/core/utils/Constants.kt
```

| Ambiente | Valor de `API_BASE_URL` |
|---|---|
| Emulador Android (padrão) | `http://10.0.2.2:8080/` |
| Dispositivo físico na rede local | `http://<IP-da-máquina>:8080/` |

### Rodar pelo Android Studio

1. Abra o diretório raiz `teste-sidia/mobile` no Android Studio.
2. Aguarde a sincronização do Gradle.
3. Selecione o dispositivo/emulador desejado.
4. Clique em **Run ▶** ou pressione `Shift+F10`.

### Gerar APK de debug pela linha de comando

```bash
# Na raiz do projeto mobile (onde está o settings.gradle)
./gradlew assembleDebug
```

O APK gerado estará em:

```
app/build/outputs/apk/debug/app-debug.apk
```

### Instalar o APK em dispositivo via ADB

```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

### Gerar APK de release (assinado)

1. No Android Studio: **Build → Generate Signed Bundle / APK → APK**
2. Informe o keystore, alias e senhas.
3. Selecione o build variant **release** e conclua.

Ou via linha de comando (exige keystore configurado no `app/build.gradle`):

```bash
./gradlew assembleRelease
```

### Executar os testes

```bash
./gradlew test           # testes unitários
./gradlew connectedTest  # testes instrumentados (requer device/emulador conectado)
```

---

## API Backend

O backend .NET 8 está em `api-service/`, usando Clean Architecture:

```text
api-service/
  src/
    GeoTracker.Api
    GeoTracker.Application
    GeoTracker.Domain
    GeoTracker.Infrastructure
  tests/
    GeoTracker.UnitTests
    GeoTracker.IntegrationTests
```


## Frontend

O frontend Angular 20 está em `frontend/`, usando standalone components, Signals, Angular Material, Leaflet, Leaflet.heat e Chart.js.

Principais telas:

- Login com JWT
- Dashboard executivo
- Usuários com busca, paginação e ordenação
- Histórico com mapa, rota, heatmap, timeline, gráfico e tabela

Execução:

Para subir API + MongoDB + frontend:

```bash
cd teste-sidia
docker compose up --build -d
```

Para subir frontend local:
```bash
cd frontend
npm install
npm start
```
