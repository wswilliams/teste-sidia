using GeoTracker.Domain.Entities;
using GeoTracker.Domain.Interfaces;
using GeoTracker.Infrastructure.MongoDb;
using MongoDB.Driver;

namespace GeoTracker.Infrastructure.Repositories;

public class UserRepository : IUserRepository
{
    private readonly MongoDbContext _context;

    public UserRepository(MongoDbContext context)
    {
        _context = context;
    }

    public async Task CreateAsync(User user, CancellationToken cancellationToken)
    {
        await _context.Users.InsertOneAsync(user, cancellationToken: cancellationToken);
    }

    public async Task<User?> GetByEmailAsync(string email, CancellationToken cancellationToken)
    {
        return await _context.Users
            .Find(x => x.Email == email.Trim().ToLowerInvariant())
            .FirstOrDefaultAsync(cancellationToken);
    }

    public async Task<User?> GetByIdAsync(string id, CancellationToken cancellationToken)
    {
        return await _context.Users
            .Find(x => x.Id == id)
            .FirstOrDefaultAsync(cancellationToken);
    }

    public async Task<IReadOnlyList<User>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _context.Users
            .Find(FilterDefinition<User>.Empty)
            .SortBy(x => x.Name)
            .ToListAsync(cancellationToken);
    }
}
