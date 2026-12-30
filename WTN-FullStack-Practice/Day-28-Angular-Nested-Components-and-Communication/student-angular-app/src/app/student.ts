import { Component } from '@angular/core';
import { StudentCard } from './student-card/student-card';

@Component({
  selector: 'app-student',
  standalone: true,
  imports: [StudentCard],
  templateUrl: './student.html',
  styleUrl: './student.css'
})
export class Student {
  selectedStudent = '';

  students = [
    { id: 101, name: 'Charitha', department: 'ECE', marks: 85 },
    { id: 102, name: 'Rahul', department: 'CSE', marks: 92 },
    { id: 103, name: 'Priya', department: 'EEE', marks: 78 }
  ];

  onStudentSelected(name: string) {
    this.selectedStudent = name;
  }
}