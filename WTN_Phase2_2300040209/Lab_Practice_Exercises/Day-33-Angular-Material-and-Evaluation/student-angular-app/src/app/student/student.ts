
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-student',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './student.html',
  styleUrl: './student.css'
})
export class Student {

  studentId = 101;
  studentName = 'Charitha';
  department = 'Electronics and Communication';
  email = 'charitha@example.com';
  marks = 85;

  profileImage = 'https://placehold.co/150x150?text=Student';
  showDetails = true;

  updateMarks() {
    this.marks = this.marks + 5;
  }

  toggleDetails() {
    this.showDetails = !this.showDetails;
  }

  resetDetails() {
    this.studentName = 'Charitha';
    this.department = 'Electronics and Communication';
    this.email = 'charitha@example.com';
    this.marks = 85;
  }
}
