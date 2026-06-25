using FluentValidation;
using GeoTracker.Application.Auth.Dtos;
using GeoTracker.Application.Common.Interfaces;
using GeoTracker.Domain.Exceptions;
using GeoTracker.Domain.Interfaces;

namespace GeoTracker.Application.Auth.Commands;

public class LoginUseCase
{
    private readonly IUserRepository _users;
    private readonly IPasswordHasher _passwordHasher;
    private readonly IJwtService _jwtService;
    private readonly IValidator<LoginCommand> _validator;

    public LoginUseCase(
        IUserRepository users,
        IPasswordHasher passwordHasher,
        IJwtService jwtService,
        IValidator<LoginCommand> validator)
    {
        _users = users;
        _passwordHasher = passwordHasher;
        _jwtService = jwtService;
        _validator = validator;
    }

    public async Task<AuthResponse> ExecuteAsync(LoginCommand command, CancellationToken cancellationToken)
    {
        await _validator.ValidateAndThrowAsync(command, cancellationToken);

        var user = await _users.GetByEmailAsync(command.Email, cancellationToken);
        if (user is null || !_passwordHasher.Verify(command.Password, user.PasswordHash))
        {
            throw new DomainException("Credenciais inválidas.");
        }

        return new AuthResponse(_jwtService.GenerateToken(user));
    }
}
