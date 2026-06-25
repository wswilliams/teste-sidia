using GeoTracker.Application.Locations.Dtos;
using GeoTracker.Domain.Interfaces;

namespace GeoTracker.Application.Locations.Queries;

public class GetUserLocationsQuery
{
    private readonly ILocationRepository _locations;

    public GetUserLocationsQuery(ILocationRepository locations)
    {
        _locations = locations;
    }

    public async Task<IReadOnlyList<LocationDto>> ExecuteAsync(string userId, CancellationToken cancellationToken)
    {
        var locations = await _locations.GetByUserAsync(userId, cancellationToken);
        return locations.Select(LocationDto.FromEntity).ToList();
    }
}
