using FluentValidation;
using GeoTracker.Application.Auth.Dtos;
using GeoTracker.Application.Common.Interfaces;
using GeoTracker.Domain.Entities;
using GeoTracker.Domain.Exceptions;
using GeoTracker.Domain.Interfaces;

namespace GeoTracker.Application.Auth.Commands;

public class RegisterUseCase
{
    private readonly IUserRepository _users;
    private readonly IPasswordHasher _passwordHasher;
    private readonly IJwtService _jwtService;
    private readonly IValidator<RegisterCommand> _validator;

    public RegisterUseCase(
        IUserRepository users,
        IPasswordHasher passwordHasher,
        IJwtService jwtService,
        IValidator<RegisterCommand> validator)
    {
        _users = users;
        _passwordHasher = passwordHasher;
        _jwtService = jwtService;
        _validator = validator;
    }

    public async Task<AuthResponse> ExecuteAsync(RegisterCommand command, CancellationToken cancellationToken)
    {
        await _validator.ValidateAndThrowAsync(command, cancellationToken);

        var existing = await _users.GetByEmailAsync(command.Email, cancellationToken);
        if (existing is not null)
        {
            throw new DomainException("Já existe um usuário cadastrado com este email.");
        }

        var user = new User(
            command.Name,
            command.Email,
            _passwordHasher.Hash(command.Password));

        await _users.CreateAsync(user, cancellationToken);

        return new AuthResponse(_jwtService.GenerateToken(user));
    }
}
