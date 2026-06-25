namespace GeoTracker.Infrastructure.MongoDb;

public sealed class MongoDbSettings
{
    public const string SectionName = "MongoDb";

    public string ConnectionString { get; init; } = string.Empty;
    public string DatabaseName { get; init; } = string.Empty;
    public string UsersCollection { get; init; } = "users";
    public string LocationsCollection { get; init; } = "locations";
}
