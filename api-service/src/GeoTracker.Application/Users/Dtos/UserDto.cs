using GeoTracker.Domain.Entities;

namespace GeoTracker.Application.Users.Dtos;

public sealed record UserDto(
    string Id,
    string Name,
    string Email,
    string Role,
    LastLocationDto? LastLocation,
    DateTime? LastActivity)
{
    public static UserDto FromEntity(User user, Location? lastLocation = null)
    {
        var locationDto = lastLocation is not null
            ? new LastLocationDto(
                lastLocation.Position.Coordinates.Latitude,
                lastLocation.Position.Coordinates.Longitude,
                lastLocation.Timestamp)
            : null;

        return new UserDto(
            user.Id,
            user.Name,
            user.Email,
            user.Role.ToString(),
            locationDto,
            lastLocation?.Timestamp);
    }
}

public sealed record LastLocationDto(double Latitude, double Longitude, DateTime Timestamp);
