public class Employee {
    private String name;
    private String departament;
    private double salary;

    public Employee(String name, String departament, double salary) {
        this.name = name;
        this.departament = departament;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartament() {
        return departament;
    }

    public void setDepartament(String departament) {
        this.departament = departament;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" + "Name='" = name + '\'' + ", departament=" + departament + '\'' + ", salary=" + salary + '}';
    }
}
