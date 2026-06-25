using MongoDB.Bson;
using MongoDB.Bson.Serialization.Attributes;
using MongoDB.Driver.GeoJsonObjectModel;

namespace GeoTracker.Domain.Entities;

public class Location
{
    [BsonId]
    [BsonRepresentation(BsonType.ObjectId)]
    public string Id { get; private set; } = ObjectId.GenerateNewId().ToString();

    [BsonRepresentation(BsonType.ObjectId)]
    public string UserId { get; private set; }

    public GeoJsonPoint<GeoJson2DGeographicCoordinates> Position { get; private set; }
    public double AccuracyMeters { get; private set; }
    public DateTime Timestamp { get; private set; }
    public DateTime CreatedAt { get; private set; }

    private Location()
    {
        UserId = string.Empty;
        Position = new GeoJsonPoint<GeoJson2DGeographicCoordinates>(
            new GeoJson2DGeographicCoordinates(0, 0));
    }

    public Location(string userId, double latitude, double longitude, double accuracyMeters, DateTime timestamp)
    {
        Id = ObjectId.GenerateNewId().ToString();
        UserId = userId;
        Position = new GeoJsonPoint<GeoJson2DGeographicCoordinates>(
            new GeoJson2DGeographicCoordinates(longitude, latitude));
        AccuracyMeters = accuracyMeters;
        Timestamp = timestamp.Kind == DateTimeKind.Utc ? timestamp : timestamp.ToUniversalTime();
        CreatedAt = DateTime.UtcNow;
    }
}
