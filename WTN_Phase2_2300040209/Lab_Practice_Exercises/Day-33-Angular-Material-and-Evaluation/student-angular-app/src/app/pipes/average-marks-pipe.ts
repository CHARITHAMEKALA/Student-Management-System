import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'averageMarks',
})
export class AverageMarksPipe implements PipeTransform {
  transform(value: unknown, ...args: unknown[]): unknown {
    return null;
  }
}
