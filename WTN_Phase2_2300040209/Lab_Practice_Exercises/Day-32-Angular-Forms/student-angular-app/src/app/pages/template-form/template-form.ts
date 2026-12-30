import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';

@Component({
  selector: 'app-template-form',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './template-form.html',
  styleUrl: './template-form.css'
})
export class TemplateForm {

  submitted = false;

  student = {
    name: '',
    email: '',
    department: '',
    marks: 0
  };

  onSubmit(form: NgForm): void {
    if (form.valid) {
      this.submitted = true;
      console.log('Student Details:', this.student);
      form.resetForm();
    }
  }
}