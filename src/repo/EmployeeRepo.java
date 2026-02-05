package repo;

import java.util.HashMap;
import java.util.Map;

import model.Employee;

public class EmployeeRepo {
   private Map<Integer , Employee> employeeMap = new HashMap<>();

   public void saveEmployee(Employee employee){
       if(employeeMap != null){
           employeeMap.put(employee.getID(),  employee);
       }

   }
   public Employee findByID (int id){
        return employeeMap.get(id);
    }
    public Employee deleteByID (int id){
       return employeeMap.remove(id);
    }
    public Map<Integer,Employee> findAll() {
        return employeeMap;
    }
    public void update(Employee employee) {
        employeeMap.put(employee.getID(), employee);
    }

}
