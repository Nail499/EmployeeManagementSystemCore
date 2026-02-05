package model;

public class Employee {
    private int ID;
    private String name;
    private String surname;
    private String departmentName;

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    @Override
    public String toString() {
        return "Employee " +
                "| ID " + ID +
                "| Adı '" + name + '\'' +
                "| Soyadı" + surname + '\'' +
                "| Vəzifəsi'" + departmentName + '\'' +
                ' ';
    }

    public Employee(int ID, String name, String surname, String departmentName) {
        this.ID = ID;
        this.name = name;
        this.surname = surname;
        this.departmentName = departmentName;
    }
}
