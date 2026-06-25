namespace GeoTracker.Application.Locations.Commands;

public sealed record RegisterLocationCommand(
    string UserId,
    double Latitude,
    double Longitude,
    double AccuracyMeters,
    DateTime? Timestamp);
