export interface User {
  id: string;
  name: string;
  email: string;
  role: string;
  lastLocation?: LocationHistory;
  lastActivity?: string;
}

export interface UserQuery {
  search: string;
  pageIndex: number;
  pageSize: number;
  sortActive: string;
  sortDirection: 'asc' | 'desc' | '';
}

export interface PagedResult<T> {
  items: T[];
  total: number;
}

export interface LocationHistory {
  id?: string;
  userId?: string;
  latitude: number;
  longitude: number;
  accuracyMeters?: number;
  timestamp: string;
}
