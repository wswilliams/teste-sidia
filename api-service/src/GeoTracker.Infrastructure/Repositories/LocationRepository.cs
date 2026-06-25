using GeoTracker.Domain.Entities;
using GeoTracker.Domain.Interfaces;
using GeoTracker.Infrastructure.MongoDb;
using MongoDB.Driver;

namespace GeoTracker.Infrastructure.Repositories;

public class LocationRepository : ILocationRepository
{
    private readonly MongoDbContext _context;

    public LocationRepository(MongoDbContext context)
    {
        _context = context;
    }

    public async Task CreateAsync(Location location, CancellationToken cancellationToken)
    {
        await _context.Locations.InsertOneAsync(location, cancellationToken: cancellationToken);
    }

    public async Task<IReadOnlyList<Location>> GetByUserAsync(string userId, CancellationToken cancellationToken)
    {
        return await _context.Locations
            .Find(x => x.UserId == userId)
            .SortByDescending(x => x.Timestamp)
            .ToListAsync(cancellationToken);
    }

    public async Task<IReadOnlyDictionary<string, Location>> GetLastLocationPerUserAsync(IEnumerable<string> userIds, CancellationToken cancellationToken)
    {
        var ids = userIds.ToList();
        var filter = Builders<Location>.Filter.In(x => x.UserId, ids);
        var all = await _context.Locations
            .Find(filter)
            .SortByDescending(x => x.Timestamp)
            .ToListAsync(cancellationToken);

        return all
            .GroupBy(x => x.UserId)
            .ToDictionary(g => g.Key, g => g.First());
    }
}
