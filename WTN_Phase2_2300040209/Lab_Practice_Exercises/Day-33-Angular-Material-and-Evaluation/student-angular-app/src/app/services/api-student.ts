import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface ApiStudent {
  id: number;
  name: string;
  email: string;
  company: {
    name: string;
  };
}

@Injectable({
  providedIn: 'root'
})
export class ApiStudentService {

  private apiUrl = 'https://jsonplaceholder.typicode.com/users';

  constructor(private http: HttpClient) {}

  getStudents(): Observable<ApiStudent[]> {
    return this.http.get<ApiStudent[]>(this.apiUrl);
  }
}