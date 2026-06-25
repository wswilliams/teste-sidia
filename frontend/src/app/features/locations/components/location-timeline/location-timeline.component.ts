import { Component, input } from '@angular/core';
import { MatIconModule } from '@angular/material/icon';
import { LocationHistory } from '../../../../shared/models/user.models';
import { DateTimePipe } from '../../../../shared/pipes/date-time.pipe';

@Component({
  selector: 'geo-location-timeline',
  standalone: true,
  imports: [MatIconModule, DateTimePipe],
  template: `
    <ol class="timeline">
      @for (item of locations(); track item.id ?? item.timestamp) {
        <li>
          <span class="dot"><mat-icon>place</mat-icon></span>
          <div>
            <strong>{{ item.timestamp | dateTime }}</strong>
            <p>{{ item.latitude }}, {{ item.longitude }}</p>
          </div>
        </li>
      } @empty {
        <li class="empty">Sem posições para exibir.</li>
      }
    </ol>
  `,
  styles: [`
    .timeline {
      display: grid;
      gap: 14px;
      margin: 0;
      padding: 0;
      list-style: none;
    }

    li {
      display: grid;
      grid-template-columns: 34px 1fr;
      gap: 12px;
    }

    .dot {
      display: grid;
      width: 34px;
      height: 34px;
      place-items: center;
      border-radius: 999px;
      background: #e4f3f7;
      color: #0f5f79;
    }

    .dot mat-icon {
      font-size: 18px;
      height: 18px;
      width: 18px;
    }

    strong {
      display: block;
      color: #17232c;
    }

    p {
      margin: 3px 0 0;
      color: #637381;
    }

    .empty {
      display: block;
      color: #637381;
    }
  `]
})
export class LocationTimelineComponent {
  readonly locations = input<LocationHistory[]>([]);
}
