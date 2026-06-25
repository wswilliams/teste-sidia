using FluentValidation;
using GeoTracker.Domain.Entities;
using GeoTracker.Domain.Interfaces;

namespace GeoTracker.Application.Locations.Commands;

public class RegisterLocationUseCase
{
    private readonly ILocationRepository _locations;
    private readonly IValidator<RegisterLocationCommand> _validator;

    public RegisterLocationUseCase(
        ILocationRepository locations,
        IValidator<RegisterLocationCommand> validator)
    {
        _locations = locations;
        _validator = validator;
    }

    public async Task ExecuteAsync(RegisterLocationCommand command, CancellationToken cancellationToken)
    {
        await _validator.ValidateAndThrowAsync(command, cancellationToken);

        var location = new Location(
            command.UserId,
            command.Latitude,
            command.Longitude,
            command.AccuracyMeters,
            command.Timestamp ?? DateTime.UtcNow);

        await _locations.CreateAsync(location, cancellationToken);
    }
}
