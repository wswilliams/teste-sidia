using FluentValidation.TestHelper;
using GeoTracker.Application.Locations.Commands;

namespace GeoTracker.UnitTests;

public class RegisterLocationCommandValidatorTests
{
    private readonly RegisterLocationCommandValidator _validator = new();

    [Fact]
    public void Should_accept_valid_coordinates()
    {
        var command = new RegisterLocationCommand(
            "user-id",
            -3.1034,
            -60.0123,
            12,
            DateTime.UtcNow);

        var result = _validator.TestValidate(command);

        result.ShouldNotHaveAnyValidationErrors();
    }

    [Fact]
    public void Should_reject_invalid_latitude()
    {
        var command = new RegisterLocationCommand(
            "user-id",
            -100,
            -60.0123,
            12,
            DateTime.UtcNow);

        var result = _validator.TestValidate(command);

        result.ShouldHaveValidationErrorFor(x => x.Latitude);
    }
}
