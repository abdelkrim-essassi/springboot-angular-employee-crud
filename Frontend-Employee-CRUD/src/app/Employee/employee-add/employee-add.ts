import { Component } from '@angular/core';
import {FormsModule, NgForm} from '@angular/forms';
import { Router } from '@angular/router';
import {Employee} from '../../models/employee.model';
import {EmployeeService} from '../../services/employee-service';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-employee-add',
  imports: [
    FormsModule,
    RouterLink
  ],
  templateUrl: './employee-add.html',
  styleUrl: './employee-add.css'
})
export class EmployeeAdd {

  employee: Partial<Employee> = {};

  constructor(private employeeService: EmployeeService, private router: Router ) {}

  onSubmit(form: NgForm) {
    if (form.invalid) {
      alert('Please fill all fields');
      return;
    }

    this.employeeService.add(this.employee as Employee).subscribe({
      next: () => {
        // Navigate back to employees list after success
        this.router.navigate(['/employees']);
      },
      error: (err) => console.error(err)
    });
  }
}
