namespace GeoTracker.Application.Auth.Commands;

public sealed record RegisterCommand(
    string Name,
    string Email,
    string Password);
