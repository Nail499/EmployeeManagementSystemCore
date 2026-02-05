package ui;

import repo.EmployeeRepo;
import service.EmployeeService;

public class Main {
    public static void main(String[] args) {
        EmployeeRepo employeeRepo = new EmployeeRepo();
        EmployeeService employeeService = new EmployeeService(employeeRepo);

        employeeService.add(1,"Nail","Ibadov","IT");
        employeeService.add(2,"Rufet","Aliyev","IT");
        employeeService.add(3,"Ilkin","Sadiqov","IT");
        employeeService.add(4,"Ramin","Dadashov","IT");

        employeeService.printAll();
        employeeService.deleteByID(4);
        employeeService.printAll();
        employeeService.update(3,"Vusal","Babeyev","Eycar");
        employeeService.printAll();

    }
}
