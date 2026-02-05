package service;
import model.Employee;
import repo.EmployeeRepo;

public class EmployeeService {

    private EmployeeRepo employeeRepo;

    public EmployeeService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    public void add (int id, String name , String surname , String departmentName ){
        Employee employee = new Employee(id,name,surname,departmentName);
        employeeRepo.saveEmployee(employee);
    }

    public void deleteByID (int id){
        employeeRepo.deleteByID(id);
    }

    public Employee findByID (int id){
        return employeeRepo.findByID(id);
    }

    public void printAll() {
        for (Employee e : employeeRepo.findAll().values()) {
            System.out.println(e);
        }
    }


    public void update(int ID , String name , String surname , String departmentName){
        Employee employee = employeeRepo.findByID(ID);
        if(employee != null){
            employee.setName(name);
        employee.setSurname(surname);
        employee.setDepartmentName(departmentName);

        employeeRepo.update(employee);}

    }



}
