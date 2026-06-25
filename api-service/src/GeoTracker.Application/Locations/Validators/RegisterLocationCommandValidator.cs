using FluentValidation;

namespace GeoTracker.Application.Locations.Commands;

public class RegisterLocationCommandValidator : AbstractValidator<RegisterLocationCommand>
{
    public RegisterLocationCommandValidator()
    {
        RuleFor(x => x.UserId).NotEmpty();
        RuleFor(x => x.Latitude).InclusiveBetween(-90, 90);
        RuleFor(x => x.Longitude).InclusiveBetween(-180, 180);
        RuleFor(x => x.AccuracyMeters).GreaterThanOrEqualTo(0).LessThanOrEqualTo(5000);
    }
}
