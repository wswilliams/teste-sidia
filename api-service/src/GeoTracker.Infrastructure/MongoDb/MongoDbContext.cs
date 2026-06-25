using GeoTracker.Domain.Entities;
using Microsoft.Extensions.Options;
using MongoDB.Driver;

namespace GeoTracker.Infrastructure.MongoDb;

public class MongoDbContext
{
    private readonly IMongoDatabase _database;
    private readonly MongoDbSettings _settings;

    public MongoDbContext(IOptions<MongoDbSettings> settings)
    {
        _settings = settings.Value;
        var client = new MongoClient(_settings.ConnectionString);
        _database = client.GetDatabase(_settings.DatabaseName);
    }

    public IMongoCollection<User> Users => _database.GetCollection<User>(_settings.UsersCollection);
    public IMongoCollection<Location> Locations => _database.GetCollection<Location>(_settings.LocationsCollection);
}
