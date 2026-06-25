import { Injectable, inject } from '@angular/core';
import { Observable, combineLatest, map, of, catchError } from 'rxjs';
import { DashboardMetrics } from '../../../shared/models/location.models';
import { LocationHistory, PagedResult, User } from '../../../shared/models/user.models';
import { LocationService } from '../../locations/services/location.service';
import { UserService } from '../../users/services/user.service';

@Injectable({ providedIn: 'root' })
export class DashboardService {
  private readonly userService = inject(UserService);
  private readonly locationService = inject(LocationService);

  getMetrics(): Observable<DashboardMetrics> {
    const users$ = this.userService.getUsers({
      search: '',
      pageIndex: 0,
      pageSize: 500,
      sortActive: 'name',
      sortDirection: 'asc'
    });

    return combineLatest([
      users$.pipe(catchError(() => of({ items: [], total: 0 } as PagedResult<User>))),
      this.locationService.getMyLocations().pipe(catchError(() => of([] as LocationHistory[])))
    ]).pipe(
      map(([usersResult, locations]) => {
        const now = new Date();
        const todayKey = now.toISOString().slice(0, 10);
        const thirtyMinutesAgo = now.getTime() - 30 * 60 * 1000;

        const positionsToday = locations.filter((location) =>
          location.timestamp.startsWith(todayKey)
        ).length;

        const recentLocations = locations.filter(
          (location) => new Date(location.timestamp).getTime() >= thirtyMinutesAgo
        );
        const onlineUsers = recentLocations.length > 0 ? 1 : 0;

        const movementByDay = this.buildMovementByDay(locations);
        const lastLocationAt = locations[0]?.timestamp;

        return {
          totalUsers: usersResult.total,
          onlineUsers,
          activeUsers: usersResult.total,
          totalPositions: locations.length,
          positionsToday,
          averageMovement: movementByDay.length
            ? Math.round(locations.length / movementByDay.length)
            : 0,
          lastLocationAt,
          movementByDay
        };
      })
    );
  }

  private buildMovementByDay(locations: LocationHistory[]) {
    const groups = new Map<string, number>();
    locations.forEach((location) => {
      const label = new Intl.DateTimeFormat('pt-BR', { weekday: 'short' }).format(
        new Date(location.timestamp)
      );
      groups.set(label, (groups.get(label) ?? 0) + 1);
    });

    return Array.from(groups.entries()).map(([label, count]) => ({ label, count }));
  }
}
