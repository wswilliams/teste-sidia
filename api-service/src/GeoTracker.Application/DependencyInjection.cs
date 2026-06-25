using FluentValidation;
using GeoTracker.Application.Auth.Commands;
using GeoTracker.Application.Locations.Commands;
using GeoTracker.Application.Locations.Queries;
using GeoTracker.Application.Users.Queries;
using Microsoft.Extensions.DependencyInjection;

namespace GeoTracker.Application;

public static class DependencyInjection
{
    public static IServiceCollection AddApplication(this IServiceCollection services)
    {
        services.AddScoped<RegisterUseCase>();
        services.AddScoped<LoginUseCase>();
        services.AddScoped<RegisterLocationUseCase>();
        services.AddScoped<GetUserLocationsQuery>();
        services.AddScoped<GetUsersQuery>();
        services.AddScoped<GetUserByIdQuery>();
        services.AddValidatorsFromAssemblyContaining<RegisterCommandValidator>();

        return services;
    }
}
