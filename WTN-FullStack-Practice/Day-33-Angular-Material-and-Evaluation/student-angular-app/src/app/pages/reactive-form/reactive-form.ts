import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import {
  FormGroup,
  FormControl,
  Validators,
  ReactiveFormsModule
} from '@angular/forms';

@Component({
  selector: 'app-reactive-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './reactive-form.html',
  styleUrl: './reactive-form.css'
})
export class ReactiveForm {

  submitted = false;

  studentForm = new FormGroup({
    name: new FormControl('', [
      Validators.required,
      Validators.minLength(3)
    ]),
    email: new FormControl('', [
      Validators.required,
      Validators.email
    ]),
    department: new FormControl('', Validators.required),
    marks: new FormControl(0, [
      Validators.required,
      Validators.min(0),
      Validators.max(100)
    ])
  });

  onSubmit(): void {
    if (this.studentForm.valid) {
      this.submitted = true;
      console.log('Reactive Form Data:', this.studentForm.value);
      this.studentForm.reset();
    }
  }
}