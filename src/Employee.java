public class Employee {
    private static int idCounter;
    private int id;
    private String name;
    private int departament;
    private double salary;

    public Employee(String name, int departament, double salary) {
        this.name = name;
        this.departament = departament;
        this.salary = salary;
        this.id = idCounter++;
    }

    public int getId() {
        return id;
    }

    public String getName() {
         return name;
    }

    public int getDepartament() {
        return departament;
    }

    public double getSalary() {
        return salary;
    }

    public void setDepartament(int departament) {
        this.departament = departament;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override

    public String toString() {
        return "ID: " + id + ". Ф.И.О = " + name + ", Отдел: " + departament + ", Зарплата: " + salary;
    }

    public void printInfo() {
        System.out.println("Ф.И.О: " + name + ", Зарплата: " + salary);
    }
}
