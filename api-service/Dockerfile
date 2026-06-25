FROM mcr.microsoft.com/dotnet/aspnet:8.0 AS base
WORKDIR /app
EXPOSE 8080

FROM mcr.microsoft.com/dotnet/sdk:8.0 AS build
WORKDIR /src
COPY GeoTracker.sln ./
COPY src/GeoTracker.Api/GeoTracker.Api.csproj src/GeoTracker.Api/
COPY src/GeoTracker.Application/GeoTracker.Application.csproj src/GeoTracker.Application/
COPY src/GeoTracker.Domain/GeoTracker.Domain.csproj src/GeoTracker.Domain/
COPY src/GeoTracker.Infrastructure/GeoTracker.Infrastructure.csproj src/GeoTracker.Infrastructure/
COPY tests/GeoTracker.UnitTests/GeoTracker.UnitTests.csproj tests/GeoTracker.UnitTests/
COPY tests/GeoTracker.IntegrationTests/GeoTracker.IntegrationTests.csproj tests/GeoTracker.IntegrationTests/
RUN dotnet restore GeoTracker.sln
COPY . .
RUN dotnet publish src/GeoTracker.Api/GeoTracker.Api.csproj -c Release -o /app/publish --no-restore

FROM base AS final
WORKDIR /app
COPY --from=build /app/publish .
ENTRYPOINT ["dotnet", "GeoTracker.Api.dll"]
