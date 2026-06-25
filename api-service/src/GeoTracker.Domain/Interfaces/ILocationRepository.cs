using GeoTracker.Domain.Entities;

namespace GeoTracker.Domain.Interfaces;

public interface ILocationRepository
{
    Task CreateAsync(Location location, CancellationToken cancellationToken);
    Task<IReadOnlyList<Location>> GetByUserAsync(string userId, CancellationToken cancellationToken);
    Task<IReadOnlyDictionary<string, Location>> GetLastLocationPerUserAsync(IEnumerable<string> userIds, CancellationToken cancellationToken);
}
