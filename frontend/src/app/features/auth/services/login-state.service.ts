import { Injectable, signal } from '@angular/core';

export type AuthMode = 'login' | 'register';

@Injectable()
export class LoginStateService {
  readonly loading = signal(false);
  readonly error = signal<string | null>(null);
  readonly mode = signal<AuthMode>('login');

  toggleMode(): void {
    this.error.set(null);
    this.mode.update((m) => (m === 'login' ? 'register' : 'login'));
  }
}
