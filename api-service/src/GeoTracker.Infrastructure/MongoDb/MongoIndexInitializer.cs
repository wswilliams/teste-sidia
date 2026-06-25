using GeoTracker.Domain.Entities;
using MongoDB.Driver;

namespace GeoTracker.Infrastructure.MongoDb;

public class MongoIndexInitializer
{
    private readonly MongoDbContext _context;

    public MongoIndexInitializer(MongoDbContext context)
    {
        _context = context;
    }

    public async Task InitializeAsync(CancellationToken cancellationToken = default)
    {
        var emailIndex = Builders<User>.IndexKeys.Ascending(x => x.Email);
        await _context.Users.Indexes.CreateOneAsync(
            new CreateIndexModel<User>(
                emailIndex,
                new CreateIndexOptions { Unique = true, Name = "ux_users_email" }),
            cancellationToken: cancellationToken);

        var geoIndex = Builders<Location>.IndexKeys.Geo2DSphere(x => x.Position);
        await _context.Locations.Indexes.CreateOneAsync(
            new CreateIndexModel<Location>(
                geoIndex,
                new CreateIndexOptions { Name = "idx_locations_position_2dsphere" }),
            cancellationToken: cancellationToken);

        var userTimeIndex = Builders<Location>.IndexKeys
            .Ascending(x => x.UserId)
            .Descending(x => x.Timestamp);

        await _context.Locations.Indexes.CreateOneAsync(
            new CreateIndexModel<Location>(
                userTimeIndex,
                new CreateIndexOptions { Name = "idx_locations_user_timestamp" }),
            cancellationToken: cancellationToken);
    }
}
