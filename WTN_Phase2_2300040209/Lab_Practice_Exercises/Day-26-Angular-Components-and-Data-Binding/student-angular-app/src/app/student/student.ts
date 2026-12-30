import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-student',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './student.html',
  styleUrl: './student.css'
})
export class Student {
  searchText = '';
  selectedDepartment = 'All';
  currentDate = new Date();

  students = [
    { id: 101, name: 'Charitha', department: 'ECE', marks: 85, fee: 25000, active: true },
    { id: 102, name: 'Rahul', department: 'CSE', marks: 92, fee: 30000, active: true },
    { id: 103, name: 'Priya', department: 'EEE', marks: 78, fee: 22000, active: false },
    { id: 104, name: 'Kiran', department: 'CSE', marks: 88, fee: 30000, active: true },
    { id: 105, name: 'Sneha', department: 'ECE', marks: 95, fee: 25000, active: false }
  ];

  get filteredStudents() {
    return this.students.filter(student =>
      student.name.toLowerCase().includes(this.searchText.toLowerCase()) &&
      (this.selectedDepartment === 'All' ||
        student.department === this.selectedDepartment)
    );
  }

  getStatus(marks: number): string {
    if (marks >= 90) return 'Excellent';
    if (marks >= 75) return 'Good';
    return 'Needs Improvement';
  }
}