import { Component, computed, inject, signal } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatTableModule } from '@angular/material/table';
import { combineLatest } from 'rxjs';
import { PageHeaderComponent } from '../../../../shared/components/page-header/page-header.component';
import { HeatmapPoint, MovementByDay } from '../../../../shared/models/location.models';
import { LocationHistory, User } from '../../../../shared/models/user.models';
import { DateTimePipe } from '../../../../shared/pipes/date-time.pipe';
import { UserService } from '../../../users/services/user.service';
import { LocationTimelineComponent } from '../../components/location-timeline/location-timeline.component';
import { MovementChartComponent } from '../../components/movement-chart/movement-chart.component';
import { RouteMapComponent } from '../../components/route-map/route-map.component';
import { LocationService } from '../../services/location.service';

@Component({
  selector: 'geo-user-history',
  standalone: true,
  imports: [
    RouterLink,
    MatButtonModule,
    MatIconModule,
    MatTableModule,
    PageHeaderComponent,
    DateTimePipe,
    RouteMapComponent,
    LocationTimelineComponent,
    MovementChartComponent
  ],
  templateUrl: './user-history.component.html',
  styleUrl: './user-history.component.scss'
})
export class UserHistoryComponent {
  private readonly route = inject(ActivatedRoute);
  private readonly userService = inject(UserService);
  private readonly locationService = inject(LocationService);

  readonly user = signal<User | null>(null);
  readonly locations = signal<LocationHistory[]>([]);
  readonly heatmap = signal<HeatmapPoint[]>([]);
  readonly movementByDay = signal<MovementByDay[]>([]);
  readonly loading = signal(true);
  readonly displayedColumns = ['timestamp', 'latitude', 'longitude', 'accuracyMeters'];
  readonly latest = computed(() => this.locations()[0] ?? null);

  constructor() {
    const userId = this.route.snapshot.paramMap.get('id') ?? '';

    combineLatest([
      this.userService.getUser(userId),
      this.locationService.getUserLocations(userId),
      this.locationService.getMovementByDay(userId)
    ]).subscribe({
      next: ([user, locations, movementByDay]) => {
        this.user.set(user);
        this.locations.set(locations);
        this.heatmap.set(this.buildHeatmap(locations));
        this.movementByDay.set(movementByDay);
        this.loading.set(false);
      },
      error: () => {
        this.loading.set(false);
      }
    });
  }

  private buildHeatmap(locations: LocationHistory[]): HeatmapPoint[] {
    const groups = new Map<string, HeatmapPoint>();

    locations.forEach((location) => {
      const latitude = Number(location.latitude.toFixed(4));
      const longitude = Number(location.longitude.toFixed(4));
      const key = `${latitude}:${longitude}`;
      const current = groups.get(key);

      groups.set(key, {
        latitude,
        longitude,
        count: current ? current.count + 1 : 1
      });
    });

    return Array.from(groups.values());
  }
}
