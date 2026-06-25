using GeoTracker.Application.Users.Dtos;
using GeoTracker.Application.Users.Queries;
using Microsoft.AspNetCore.Authorization;
using Microsoft.AspNetCore.Mvc;

namespace GeoTracker.Api.Controllers;

[ApiController]
[Authorize]
[Route("api/users")]
public class UsersController : ControllerBase
{
    [HttpGet]
    [ProducesResponseType(typeof(IReadOnlyList<UserDto>), StatusCodes.Status200OK)]
    public async Task<ActionResult<IReadOnlyList<UserDto>>> GetUsers(
        [FromServices] GetUsersQuery query,
        CancellationToken cancellationToken)
    {
        var users = await query.ExecuteAsync(cancellationToken);
        return Ok(users);
    }

    [HttpGet("{id}")]
    [ProducesResponseType(typeof(UserDto), StatusCodes.Status200OK)]
    [ProducesResponseType(StatusCodes.Status404NotFound)]
    public async Task<ActionResult<UserDto>> GetUserById(
        string id,
        [FromServices] GetUserByIdQuery query,
        CancellationToken cancellationToken)
    {
        var user = await query.ExecuteAsync(id, cancellationToken);
        return user is null ? NotFound() : Ok(user);
    }
}
