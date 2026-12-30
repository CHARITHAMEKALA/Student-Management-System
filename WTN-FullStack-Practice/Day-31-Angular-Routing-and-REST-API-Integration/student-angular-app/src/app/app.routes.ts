import { Routes } from '@angular/router';
import { Home } from './pages/home/home';
import { About } from './pages/about/about';
import { Student } from './student';
import { ApiStudents } from './pages/api-students/api-students';

export const routes: Routes = [
  { path: '', component: Home },
  { path: 'about', component: About },
  { path: 'students', component: Student },
  { path: 'api-students', component: ApiStudents },
  { path: '**', redirectTo: '' }
];