import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EmployeeService } from '../../services/employee-service';
import {RouterLink} from '@angular/router';

@Component({
  selector: 'app-employee',
  standalone: true,
  templateUrl: './employee-component.html',
  styleUrls: ['./employee-component.css'],
  imports: [CommonModule, RouterLink]
})
export class EmployeeComponent implements OnInit {
  employees: any[] = [];

  constructor(private employeeService: EmployeeService) {}

  ngOnInit(): void {
    this.employeeService.getAllEmployees().subscribe((data) => {
      this.employees = data;
    });
  }


  handleDeleteEmployee(e: any) {
    if (confirm('Are you sure you want to delete this employee?')) {
      this.employeeService.delete(e.id).subscribe({
        next: () => {
          // Remove the deleted employee from the local array
          this.employees = this.employees.filter(emp => emp.id !== e.id);
        },
        error: (err) => console.error('Error deleting employee:', err)
      });
    }
  }


}
