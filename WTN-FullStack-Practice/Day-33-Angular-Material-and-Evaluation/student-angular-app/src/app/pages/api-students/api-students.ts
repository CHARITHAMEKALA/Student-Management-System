import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ApiStudentService, ApiStudent } from '../../services/api-student';

@Component({
  selector: 'app-api-students',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './api-students.html',
  styleUrl: './api-students.css'
})
export class ApiStudents implements OnInit {

  students: ApiStudent[] = [];
  loading = true;
  errorMessage = '';

  constructor(
    private apiStudentService: ApiStudentService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.apiStudentService.getStudents().subscribe({
      next: (data) => {
        this.students = [...data];
        this.loading = false;
        this.cdr.detectChanges();

        console.log('Total students displayed:', this.students.length);
      },
      error: (error) => {
        console.error('API error:', error);
        this.errorMessage = 'Unable to load students. Please try again.';
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }
}