import { AfterViewInit, Component, ElementRef, OnChanges, OnDestroy, ViewChild, input } from '@angular/core';
import { Chart, BarController, BarElement, CategoryScale, LinearScale, Tooltip } from 'chart.js';
import { MovementByDay } from '../../../../shared/models/location.models';

Chart.register(BarController, BarElement, CategoryScale, LinearScale, Tooltip);

@Component({
  selector: 'geo-movement-chart',
  standalone: true,
  template: '<div class="chart"><canvas #canvas></canvas></div>',
  styles: [`
    .chart {
      height: 260px;
    }
  `]
})
export class MovementChartComponent implements AfterViewInit, OnChanges, OnDestroy {
  @ViewChild('canvas') private readonly canvas?: ElementRef<HTMLCanvasElement>;

  readonly data = input<MovementByDay[]>([]);
  private chart?: Chart;

  ngAfterViewInit(): void {
    this.render();
  }

  ngOnChanges(): void {
    this.render();
  }

  ngOnDestroy(): void {
    this.chart?.destroy();
  }

  private render(): void {
    const canvas = this.canvas?.nativeElement;
    if (!canvas) {
      return;
    }

    this.chart?.destroy();
    this.chart = new Chart(canvas, {
      type: 'bar',
      data: {
        labels: this.data().map((item) => item.label),
        datasets: [
          {
            label: 'Posições',
            data: this.data().map((item) => item.count),
            backgroundColor: '#426b49',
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
