import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable, map } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { HeatmapPoint, MovementByDay } from '../../../shared/models/location.models';
import { LocationHistory } from '../../../shared/models/user.models';

@Injectable({ providedIn: 'root' })
export class LocationService {
  private readonly http = inject(HttpClient);

  getUserLocations(userId: string): Observable<LocationHistory[]> {
    return this.http.get<LocationHistory[]>(`${environment.apiUrl}/locations/user/${userId}`);
  }

  getMyLocations(): Observable<LocationHistory[]> {
    return this.http.get<LocationHistory[]>(`${environment.apiUrl}/locations/me`);
  }

  getHeatmap(): Observable<HeatmapPoint[]> {
    return this.http.get<HeatmapPoint[]>(`${environment.apiUrl}/locations/heatmap`);
  }

  getMovementByDay(userId: string): Observable<MovementByDay[]> {
    return this.getUserLocations(userId).pipe(
      map((locations) => {
        const groups = new Map<string, number>();
        locations.forEach((location) => {
          const label = new Intl.DateTimeFormat('pt-BR', { weekday: 'short' }).format(
            new Date(location.timestamp)
          );
          groups.set(label, (groups.get(label) ?? 0) + 1);
        });

        return Array.from(groups.entries()).map(([label, count]) => ({ label, count }));
      })
    );
  }
}
