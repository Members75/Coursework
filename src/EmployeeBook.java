

public class EmployeeBook {
    private final Employee[] employees = new Employee[10];

    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                return true;
            }
        }
        return false;
    }

    public void printAllEmployees() {
        for (Employee emp : employees) {
            if (emp != null) {
                System.out.println(emp);
            }
        }
    }

    public double getAverageSalary() {
        double sum = 0;
        int count = 0;
        for (Employee emp : employees) {
            if (emp != null) {
                sum += emp.getSalary();
                count++;
            }
        }
        return count > 0 ? sum / count : 0;
    }
    public double calculateTaxes(String taxType) {
        double totalTax = 0;
        for (Employee emp : employees) {
            if (emp != null) {
                double taxRate;
                switch (taxType) {
                    case "PROPORTIONAL":
                        taxRate = 0.13;
                        break;
                    case "PROGRESSIVE":
                        if (emp.getSalary() <= 150) {
                            taxRate = 0.13;
                        } else if (emp.getSalary() <= 350) {
                            taxRate = 0.17;
                        } else {
                            taxRate = 0.21;
                        }
                        break;
                    default:
                        throw new IllegalArgumentException("Неизвестный тип налога: " + taxType);
                }
                totalTax += emp.getSalary() * taxRate;
            }
        }
        return totalTax;
    }

    public void indexSalariesByDepartment(int department, double percent) {
        for (Employee emp : employees) {
            if (emp == null) continue;
            if (emp.getDepartament() == department) {
                emp.setSalary(emp.getSalary() * (1 + percent / 100));
            }
        }
    }

    public void findFirstEmployeeByDepartmentAndSalary(int department, double minSalary) {
        for (int i = 0; i < employees.length; i++) {
            Employee emp = employees[i];
            if (emp != null && emp.getDepartament() == department && emp.getSalary() > minSalary) {
                System.out.println("Позиция в списке: " + (i + 1));
                emp.printInfo();
                break;
            }
        }
    }

    public void findEmployeesBySalary(double maxSalary, int employeeNumber) {
        int foundCount = 0;
        int index = 0;
        while (index < employees.length && foundCount < employeeNumber) {
            Employee emp = employees[index];
            if (emp != null && emp.getSalary() < maxSalary) {
                emp.printInfo();
                foundCount++;
            }
            index++;
        }
    }

    public boolean containsEmployee(Employee employee) {
        for (Employee emp : employees) {
            if (emp != null && emp.equals(employee)) {
                return true;
            }
        }
        return false;
    }

    public Employee getEmployeeById(int id) {
        for (Employee emp : employees) {
            if (emp != null && emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }
}
