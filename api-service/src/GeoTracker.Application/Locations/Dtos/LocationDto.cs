using GeoTracker.Domain.Entities;

namespace GeoTracker.Application.Locations.Dtos;

public sealed record LocationDto(
    string Id,
    string UserId,
    double Latitude,
    double Longitude,
    double AccuracyMeters,
    DateTime Timestamp)
{
    public static LocationDto FromEntity(Location location)
    {
        var coordinates = location.Position.Coordinates;
        return new LocationDto(
            location.Id,
            location.UserId,
            coordinates.Latitude,
            coordinates.Longitude,
            location.AccuracyMeters,
            location.Timestamp);
    }
}
