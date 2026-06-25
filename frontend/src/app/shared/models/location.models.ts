export interface HeatmapPoint {
  latitude: number;
  longitude: number;
  count: number;
}

export interface MovementByDay {
  label: string;
  count: number;
}

export interface DashboardMetrics {
  totalUsers: number;
  onlineUsers: number;
  activeUsers: number;
  totalPositions: number;
  positionsToday: number;
  averageMovement: number;
  lastLocationAt?: string;
  movementByDay: MovementByDay[];
}
