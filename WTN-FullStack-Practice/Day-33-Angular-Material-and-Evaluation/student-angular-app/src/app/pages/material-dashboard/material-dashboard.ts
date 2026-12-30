import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

import { MatCardModule } from '@angular/material/card';
import { MatToolbarModule } from '@angular/material/toolbar';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatTableModule } from '@angular/material/table';
import { MatChipsModule } from '@angular/material/chips';

import { AverageMarksPipe } from '../../pipes/average-marks.pipe';

interface Student {
  id: number;
  name: string;
  department: string;
  email: string;
  marks: number;
}

@Component({
  selector: 'app-material-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    MatCardModule,
    MatToolbarModule,
    MatButtonModule,
    MatIconModule,
    MatTableModule,
    MatChipsModule,
    AverageMarksPipe
  ],
  templateUrl: './material-dashboard.html',
  styleUrl: './material-dashboard.css'
})
export class MaterialDashboard {

  displayedColumns: string[] = [
    'id',
    'name',
    'department',
    'email',
    'marks',
    'action'
  ];

  students: Student[] = [
    {
      id: 101,
      name: 'Charitha',
      department: 'ECE',
      email: 'charitha@example.com',
      marks: 92
    },
    {
      id: 102,
      name: 'Rahul',
      department: 'CSE',
      email: 'rahul@example.com',
      marks: 85
    },
    {
      id: 103,
      name: 'Priya',
      department: 'IT',
      email: 'priya@example.com',
      marks: 88
    },
    {
      id: 104,
      name: 'Arjun',
      department: 'EEE',
      email: 'arjun@example.com',
      marks: 76
    }
  ];

  addStudent(): void {
    const newId = Math.max(
      100,
      ...this.students.map(student => student.id)
    ) + 1;

    this.students = [
      ...this.students,
      {
        id: newId,
        name: 'New Student',
        department: 'CSE',
        email: 'newstudent@example.com',
        marks: 80
      }
    ];
  }

  deleteStudent(id: number): void {
    this.students = this.students.filter(
      student => student.id !== id
    );
  }
}