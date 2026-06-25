import { formatDate } from '@angular/common';
import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'dateTime',
  standalone: true
})
export class DateTimePipe implements PipeTransform {
  transform(value?: string | Date | null): string {
    if (!value) {
      return '-';
    }

    return formatDate(value, 'dd/MM/yyyy HH:mm', 'pt-BR');
  }
}
