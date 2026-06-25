using GeoTracker.Domain.Exceptions;

namespace GeoTracker.Domain.ValueObjects;

public sealed record Email
{
    public string Value { get; }

    public Email(string value)
    {
        if (string.IsNullOrWhiteSpace(value) || !value.Contains('@', StringComparison.Ordinal))
        {
            throw new DomainException("Email inválido.");
        }

        Value = value.Trim().ToLowerInvariant();
    }

    public override string ToString() => Value;
}
