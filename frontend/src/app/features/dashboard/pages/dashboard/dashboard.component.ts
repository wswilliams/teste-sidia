import { AfterViewInit, Component, ElementRef, OnDestroy, ViewChild, computed, inject, signal } from '@angular/core';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { RouterLink } from '@angular/router';
import { Chart, BarController, BarElement, CategoryScale, LinearScale, Tooltip } from 'chart.js';
import { PageHeaderComponent } from '../../../../shared/components/page-header/page-header.component';
import { StatCardComponent } from '../../../../shared/components/stat-card/stat-card.component';
import { DashboardMetrics } from '../../../../shared/models/location.models';
import { DateTimePipe } from '../../../../shared/pipes/date-time.pipe';
import { DashboardService } from '../../services/dashboard.service';

Chart.register(BarController, BarElement, CategoryScale, LinearScale, Tooltip);

@Component({
  selector: 'geo-dashboard',
  standalone: true,
  imports: [
    RouterLink,
    MatButtonModule,
    MatIconModule,
    PageHeaderComponent,
    StatCardComponent,
    DateTimePipe
  ],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.scss'
})
export class DashboardComponent implements AfterViewInit, OnDestroy {
  @ViewChild('movementChart') private readonly movementChart?: ElementRef<HTMLCanvasElement>;

  private readonly dashboardService = inject(DashboardService);
  private chart?: Chart;

  readonly metrics = signal<DashboardMetrics | null>(null);
  readonly loading = signal(true);
  readonly lastLocationLabel = computed(() => this.metrics()?.lastLocationAt ?? null);

  constructor() {
    this.dashboardService.getMetrics().subscribe({
      next: (metrics) => {
        this.metrics.set(metrics);
        this.loading.set(false);
        setTimeout(() => this.renderChart(), 0);
      },
      error: () => {
        this.loading.set(false);
      }
    });
  }

  ngAfterViewInit(): void {
    if (this.metrics()) {
      this.renderChart();
    }
  }

  ngOnDestroy(): void {
    this.chart?.destroy();
  }

  private renderChart(): void {
    const canvas = this.movementChart?.nativeElement;
    const metrics = this.metrics();

    if (!canvas || !metrics) {
      return;
    }

    this.chart?.destroy();
    this.chart = new Chart(canvas, {
      type: 'bar',
      data: {
        labels: metrics.movementByDay.map((item) => item.label),
        datasets: [
          {
            label: 'Movimentações',
            data: metrics.movementByDay.map((item) => item.count),
            backgroundColor: '#0f5f79',
            borderRadius: 6
          }
        ]
      },
      options: {
        responsive: true,
        maintainAspectRatio: false,
        plugins: {
          legend: { display: false }
        },
        scales: {
          y: {
            beginAtZero: true,
            ticks: { precision: 0 }
          }
        }
      }
    });
  }
}
