import { Routes } from '@angular/router';

import { Home } from './pages/home/home';
import { About } from './pages/about/about';
import { Student } from './student';
import { ApiStudents } from './pages/api-students/api-students';
import { TemplateForm } from './pages/template-form/template-form';
import { ReactiveForm } from './pages/reactive-form/reactive-form';
import { MaterialDashboard } from './pages/material-dashboard/material-dashboard';

export const routes: Routes = [
  { path: '', component: MaterialDashboard },
  { path: 'dashboard', component: MaterialDashboard },
  { path: 'home', component: Home },
  { path: 'about', component: About },
  { path: 'students', component: Student },
  { path: 'api-students', component: ApiStudents },
  { path: 'template-form', component: TemplateForm },
  { path: 'reactive-form', component: ReactiveForm },
  { path: '**', redirectTo: '' }
];