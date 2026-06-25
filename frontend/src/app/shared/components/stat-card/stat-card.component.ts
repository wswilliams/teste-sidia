import { Component, input } from '@angular/core';
import { MatIconModule } from '@angular/material/icon';

@Component({
  selector: 'geo-stat-card',
  standalone: true,
  imports: [MatIconModule],
  template: `
    <article class="stat-card">
      <div class="icon"><mat-icon>{{ icon() }}</mat-icon></div>
      <div>
        <p>{{ label() }}</p>
        <strong>{{ value() }}</strong>
        <span>{{ hint() }}</span>
      </div>
    </article>
  `,
  styles: [`
    .stat-card {
      display: grid;
      grid-template-columns: 42px 1fr;
      gap: 12px;
      min-height: 112px;
      padding: 18px;
      border: 1px solid #dbe5ea;
      border-radius: 8px;
      background: #ffffff;
    }

    .icon {
      display: grid;
      width: 42px;
      height: 42px;
      place-items: center;
      border-radius: 8px;
      background: #e4f3f7;
      color: #0f5f79;
    }

    p {
      margin: 0 0 8px;
      color: #637381;
      font-size: 0.85rem;
    }

    strong {
      display: block;
      color: #17232c;
      font-size: 1.65rem;
      line-height: 1;
    }

    span {
      display: block;
      margin-top: 8px;
      color: #637381;
      font-size: 0.82rem;
    }
  `]
})
export class StatCardComponent {
  readonly icon = input.required<string>();
  readonly label = input.required<string>();
  readonly value = input.required<string | number>();
  readonly hint = input('');
}
