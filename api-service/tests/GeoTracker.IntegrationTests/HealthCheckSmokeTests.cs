using Microsoft.AspNetCore.Mvc.Testing;

namespace GeoTracker.IntegrationTests;

public class HealthCheckSmokeTests
{
    [Fact(Skip = "Requires MongoDB configuration for full application startup.")]
    public async Task Swagger_should_be_available_in_development()
    {
        await using var factory = new WebApplicationFactory<Program>();
        var client = factory.CreateClient();

        var response = await client.GetAsync("/swagger/v1/swagger.json");

        response.EnsureSuccessStatusCode();
    }
}
