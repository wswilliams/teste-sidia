using GeoTracker.Domain.Entities;

namespace GeoTracker.Application.Common.Interfaces;

public interface IJwtService
{
    string GenerateToken(User user);
}
