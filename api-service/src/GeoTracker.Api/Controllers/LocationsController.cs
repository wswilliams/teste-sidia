using System.Security.Claims;
using GeoTracker.Application.Locations.Commands;
using GeoTracker.Application.Locations.Dtos;
using GeoTracker.Application.Locations.Queries;
using Microsoft.AspNetCore.Authorization;
using Microsoft.AspNetCore.Mvc;
using Microsoft.IdentityModel.JsonWebTokens;

namespace GeoTracker.Api.Controllers;

[ApiController]
[Authorize]
[Route("api/locations")]
public class LocationsController : ControllerBase
{
    [HttpPost]
    [ProducesResponseType(StatusCodes.Status201Created)]
    public async Task<IActionResult> RegisterLocation(
        [FromBody] RegisterLocationRequest request,
        [FromServices] RegisterLocationUseCase useCase,
        CancellationToken cancellationToken)
    {
        var userId = User.FindFirstValue(JwtRegisteredClaimNames.Sub)
            ?? User.FindFirstValue(ClaimTypes.NameIdentifier);

        if (string.IsNullOrWhiteSpace(userId))
        {
            return Unauthorized();
        }

        await useCase.ExecuteAsync(
            new RegisterLocationCommand(
                userId,
                request.Latitude,
                request.Longitude,
                request.AccuracyMeters,
                request.GetTimestamp()),
            cancellationToken);

        return Created("api/locations/me", null);
    }

    [HttpGet("me")]
    [ProducesResponseType(typeof(IReadOnlyList<LocationDto>), StatusCodes.Status200OK)]
    public async Task<ActionResult<IReadOnlyList<LocationDto>>> GetMyLocations(
        [FromServices] GetUserLocationsQuery query,
        CancellationToken cancellationToken)
    {
        var userId = User.FindFirstValue(JwtRegisteredClaimNames.Sub)
            ?? User.FindFirstValue(ClaimTypes.NameIdentifier);

        if (string.IsNullOrWhiteSpace(userId))
        {
            return Unauthorized();
        }

        var locations = await query.ExecuteAsync(userId, cancellationToken);
        return Ok(locations);
    }

    [HttpGet("user/{userId}")]
    [ProducesResponseType(typeof(IReadOnlyList<LocationDto>), StatusCodes.Status200OK)]
    public async Task<ActionResult<IReadOnlyList<LocationDto>>> GetUserLocations(
        string userId,
        [FromServices] GetUserLocationsQuery query,
        CancellationToken cancellationToken)
    {
        var locations = await query.ExecuteAsync(userId, cancellationToken);
        return Ok(locations);
    }
}

public sealed class RegisterLocationRequest
{
    public double Latitude { get; init; }
    public double Longitude { get; init; }
    public double AccuracyMeters { get; init; }
    public DateTime? Timestamp { get; init; }
    public long? TimestampMillis { get; init; }

    public DateTime? GetTimestamp()
    {
        if (Timestamp is not null)
        {
            return Timestamp;
        }

        return TimestampMillis is null
            ? null
            : DateTimeOffset.FromUnixTimeMilliseconds(TimestampMillis.Value).UtcDateTime;
    }
}
