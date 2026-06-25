import { Component, input } from '@angular/core';

@Component({
  selector: 'geo-page-header',
  standalone: true,
  template: `
    <header class="page-header">
      <div>
        <p>{{ eyebrow() }}</p>
        <h1>{{ title() }}</h1>
      </div>
      <ng-content />
    </header>
  `,
  styles: [`
    .page-header {
      display: flex;
      align-items: flex-end;
      justify-content: space-between;
      gap: 16px;
    }

    p {
      margin: 0 0 4px;
      color: #637381;
      font-size: 0.82rem;
      font-weight: 600;
      text-transform: uppercase;
    }

    h1 {
      margin: 0;
      color: #17232c;
      font-size: clamp(1.6rem, 3vw, 2.2rem);
      line-height: 1.1;
    }

    @media (max-width: 720px) {
      .page-header {
        align-items: flex-start;
        flex-direction: column;
      }
    }
  `]
})
export class PageHeaderComponent {
  readonly eyebrow = input('GeoTracker');
  readonly title = input.required<string>();
}
