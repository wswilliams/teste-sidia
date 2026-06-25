using GeoTracker.Application.Users.Dtos;
using GeoTracker.Domain.Interfaces;

namespace GeoTracker.Application.Users.Queries;

public class GetUsersQuery
{
    private readonly IUserRepository _users;
    private readonly ILocationRepository _locations;

    public GetUsersQuery(IUserRepository users, ILocationRepository locations)
    {
        _users = users;
        _locations = locations;
    }

    public async Task<IReadOnlyList<UserDto>> ExecuteAsync(CancellationToken cancellationToken)
    {
        var users = await _users.GetAllAsync(cancellationToken);
        var lastLocations = await _locations.GetLastLocationPerUserAsync(
            users.Select(u => u.Id), cancellationToken);

        return users.Select(u =>
        {
            lastLocations.TryGetValue(u.Id, out var loc);
            return UserDto.FromEntity(u, loc);
        }).ToList();
    }
}
