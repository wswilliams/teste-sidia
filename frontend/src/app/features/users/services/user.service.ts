import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable, map } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { PagedResult, User, UserQuery } from '../../../shared/models/user.models';

@Injectable({ providedIn: 'root' })
export class UserService {
  private readonly http = inject(HttpClient);

  getUsers(query: UserQuery): Observable<PagedResult<User>> {
    const params = new HttpParams()
      .set('search', query.search)
      .set('pageIndex', query.pageIndex)
      .set('pageSize', query.pageSize)
      .set('sortActive', query.sortActive)
      .set('sortDirection', query.sortDirection);

    return this.http.get<User[]>(`${environment.apiUrl}/users`, { params }).pipe(
      map((users) => this.applyClientTableState(users, query))
    );
  }

  getUser(id: string): Observable<User> {
    return this.http.get<User>(`${environment.apiUrl}/users/${id}`);
  }

  private applyClientTableState(users: User[], query: UserQuery): PagedResult<User> {
    const normalizedSearch = query.search.trim().toLowerCase();
    const filtered = normalizedSearch
      ? users.filter((user) =>
          `${user.name} ${user.email}`.toLowerCase().includes(normalizedSearch)
        )
      : users;

    const sorted = [...filtered].sort((a, b) => {
      const direction = query.sortDirection === 'desc' ? -1 : 1;
      const active = query.sortActive as keyof User;
      const left = String(a[active] ?? '').toLowerCase();
      const right = String(b[active] ?? '').toLowerCase();
      return left.localeCompare(right) * direction;
    });

    const start = query.pageIndex * query.pageSize;
    return {
      items: sorted.slice(start, start + query.pageSize),
      total: filtered.length
    };
  }
}
