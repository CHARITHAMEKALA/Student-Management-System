import {
  Component,
  OnInit,
  OnChanges,
  DoCheck,
  AfterViewInit,
  OnDestroy,
  SimpleChanges
} from '@angular/core';

@Component({
  selector: 'app-student',
  standalone: true,
  imports: [],
  templateUrl: './student.html',
  styleUrl: './student.css'
})
export class Student implements OnInit, OnChanges, DoCheck, AfterViewInit, OnDestroy {

  studentName = 'Charitha';
  message = 'Angular Lifecycle Hooks';
  counter = 0;

  constructor() {
    console.log('1. Constructor called');
  }

  ngOnChanges(changes: SimpleChanges) {
    console.log('2. ngOnChanges called', changes);
  }

  ngOnInit() {
    console.log('3. ngOnInit called');
  }

  ngDoCheck() {
    console.log('4. ngDoCheck called');
  }

  ngAfterViewInit() {
    console.log('5. ngAfterViewInit called');
  }

  increaseCounter() {
    this.counter++;
  }

  ngOnDestroy() {
    console.log('6. ngOnDestroy called');
  }
}