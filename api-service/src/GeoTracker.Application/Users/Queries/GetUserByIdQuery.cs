using GeoTracker.Application.Users.Dtos;
using GeoTracker.Domain.Interfaces;

namespace GeoTracker.Application.Users.Queries;

public class GetUserByIdQuery
{
    private readonly IUserRepository _users;

    public GetUserByIdQuery(IUserRepository users)
    {
        _users = users;
    }

    public async Task<UserDto?> ExecuteAsync(string id, CancellationToken cancellationToken)
    {
        var user = await _users.GetByIdAsync(id, cancellationToken);
        return user is null ? null : UserDto.FromEntity(user);
    }
}
