import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'averageMarks',
  standalone: true
})
export class AverageMarksPipe implements PipeTransform {

  transform(students: { marks: number }[]): number {
    if (!students || students.length === 0) {
      return 0;
    }

    const total = students.reduce((sum, student) => sum + student.marks, 0);

    return Math.round(total / students.length);
  }
}