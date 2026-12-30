import { Injectable } from '@angular/core';

export interface Student {
  id: number;
  name: string;
  department: string;
  email: string;
  marks: number;
}

@Injectable({
  providedIn: 'root'
})
export class StudentService {

  private students: Student[] = [
    {
      id: 101,
      name: 'Charitha',
      department: 'ECE',
      email: 'charitha@example.com',
      marks: 85
    },
    {
      id: 102,
      name: 'Rahul',
      department: 'CSE',
      email: 'rahul@example.com',
      marks: 90
    },
    {
      id: 103,
      name: 'Priya',
      department: 'IT',
      email: 'priya@example.com',
      marks: 88
    }
  ];

  getStudents(): Student[] {
    return this.students;
  }

  addStudent(student: Student): void {
    this.students.push(student);
  }

  deleteStudent(id: number): void {
    this.students = this.students.filter(
      student => student.id !== id
    );
  }
}