import { Routes } from '@angular/router';
import {EmployeeComponent} from './Employee/employee-list/employee-component';
import {EmployeeAdd} from './Employee/employee-add/employee-add';


export const routes: Routes = [
  {path : "employees", component : EmployeeComponent},
  {path : "employee-add", component : EmployeeAdd},
];
