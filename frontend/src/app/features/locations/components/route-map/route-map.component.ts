import { AfterViewInit, Component, ElementRef, OnChanges, OnDestroy, SimpleChanges, ViewChild, input } from '@angular/core';
import * as L from 'leaflet';
import 'leaflet.heat';
import { HeatmapPoint } from '../../../../shared/models/location.models';
import { LocationHistory } from '../../../../shared/models/user.models';

@Component({
  selector: 'geo-route-map',
  standalone: true,
  template: '<div #map class="map"></div>',
  styles: [`
    .map {
      width: 100%;
      height: 420px;
      border: 1px solid #dbe5ea;
      border-radius: 8px;
    }
  `]
})
export class RouteMapComponent implements AfterViewInit, OnChanges, OnDestroy {
  @ViewChild('map') private readonly mapElement?: ElementRef<HTMLDivElement>;

  readonly locations = input<LocationHistory[]>([]);
  readonly heatmap = input<HeatmapPoint[]>([]);

  private map?: L.Map;
  private routeLayer?: L.Polyline;
  private markerLayer?: L.LayerGroup;
  private heatLayer?: L.Layer;

  ngAfterViewInit(): void {
    this.map = L.map(this.mapElement!.nativeElement, {
      zoomControl: true
    }).setView([-3.1034, -60.0123], 12);

    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
      maxZoom: 19,
      attribution: '&copy; OpenStreetMap'
    }).addTo(this.map);

    this.renderLayers();
  }

  ngOnChanges(_changes: SimpleChanges): void {
    this.renderLayers();
  }

  ngOnDestroy(): void {
    this.map?.remove();
  }

  private renderLayers(): void {
    if (!this.map) {
      return;
    }

    this.routeLayer?.remove();
    this.markerLayer?.remove();
    this.heatLayer?.remove();

    const route = this.locations().map((location) => [location.latitude, location.longitude] as L.LatLngTuple);
    const heat = this.heatmap().map((point) => [point.latitude, point.longitude, point.count] as [number, number, number]);

    if (heat.length) {
      this.heatLayer = L.heatLayer(heat, {
        radius: 32,
        blur: 22,
        max: Math.max(...heat.map((point) => point[2]), 1)
      }).addTo(this.map);
    }

    if (route.length) {
      this.routeLayer = L.polyline(route, {
        color: '#0f5f79',
        weight: 5,
        opacity: 0.88
      }).addTo(this.map);

      this.markerLayer = L.layerGroup(
        route.map((coordinate, index) =>
          L.circleMarker(coordinate, {
            radius: index === 0 || index === route.length - 1 ? 7 : 4,
            color: '#ffffff',
            fillColor: index === route.length - 1 ? '#426b49' : '#0f5f79',
            fillOpacity: 1,
            weight: 2
          })
        )
      ).addTo(this.map);

      this.map.fitBounds(this.routeLayer.getBounds(), { padding: [32, 32] });
    }
  }
}
