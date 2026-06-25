import { Component, ViewChild, computed, inject, signal } from '@angular/core';
import { FormControl, ReactiveFormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { MatPaginator, MatPaginatorModule, PageEvent } from '@angular/material/paginator';
import { MatSort, MatSortModule, Sort } from '@angular/material/sort';
import { MatTableModule } from '@angular/material/table';
import { RouterLink } from '@angular/router';
import { debounceTime, startWith } from 'rxjs';
import { PageHeaderComponent } from '../../../../shared/components/page-header/page-header.component';
import { DateTimePipe } from '../../../../shared/pipes/date-time.pipe';
import { User, UserQuery } from '../../../../shared/models/user.models';
import { UserService } from '../../services/user.service';

@Component({
  selector: 'geo-users-list',
  standalone: true,
  imports: [
    ReactiveFormsModule,
    RouterLink,
    MatButtonModule,
    MatFormFieldModule,
    MatIconModule,
    MatInputModule,
    MatPaginatorModule,
    MatSortModule,
    MatTableModule,
    PageHeaderComponent,
    DateTimePipe
  ],
  templateUrl: './users-list.component.html',
  styleUrl: './users-list.component.scss'
})
export class UsersListComponent {
  @ViewChild(MatPaginator) private readonly paginator?: MatPaginator;
  @ViewChild(MatSort) private readonly sort?: MatSort;

  private readonly userService = inject(UserService);

  readonly search = new FormControl('', { nonNullable: true });
  readonly users = signal<User[]>([]);
  readonly total = signal(0);
  readonly loading = signal(true);
  readonly displayedColumns = ['name', 'email', 'lastLocation', 'lastActivity', 'actions'];
  readonly empty = computed(() => !this.loading() && this.users().length === 0);

  private query: UserQuery = {
    search: '',
    pageIndex: 0,
    pageSize: 10,
    sortActive: 'name',
    sortDirection: 'asc'
  };

  constructor() {
    this.search.valueChanges.pipe(startWith(''), debounceTime(250)).subscribe((search) => {
      this.query = { ...this.query, search, pageIndex: 0 };
      this.paginator?.firstPage();
      this.loadUsers();
    });
  }

  onPage(event: PageEvent): void {
    this.query = {
      ...this.query,
      pageIndex: event.pageIndex,
      pageSize: event.pageSize
    };
    this.loadUsers();
  }

  onSort(event: Sort): void {
    this.query = {
      ...this.query,
      sortActive: event.active || 'name',
      sortDirection: event.direction
    };
    this.loadUsers();
  }

  refresh(): void {
    this.loadUsers();
  }

  private loadUsers(): void {
    this.loading.set(true);
    this.userService.getUsers(this.query).subscribe({
      next: (result) => {
        this.users.set(result.items);
        this.total.set(result.total);
        this.loading.set(false);
      },
      error: () => {
        this.users.set([]);
        this.total.set(0);
        this.loading.set(false);
      }
    });
  }
}
