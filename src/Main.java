public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();

        System.out.println("Добавление сотрудников:");
        System.out.println(book.addEmployee(new Employee("Алексеев С.И.", 3, 100)));
        System.out.println(book.addEmployee(new Employee("Петросян Е.П.", 1, 200)));
        System.out.println(book.addEmployee(new Employee("Григорьев А.А.", 4, 300)));
        System.out.println(book.addEmployee(new Employee("Чуватов Р.В.", 5, 400)));
        System.out.println(book.addEmployee(new Employee("Сенченко Е.А.", 2, 120)));
        System.out.println(book.addEmployee(new Employee("Ибрагимов Д.С.", 3, 250)));
        System.out.println(book.addEmployee(new Employee("Бъядовский Д.А.", 4, 350)));
        System.out.println(book.addEmployee(new Employee("Романов М.М.", 5, 450)));
        System.out.println(book.addEmployee(new Employee("Юдин С.А.", 3, 80)));
        System.out.println(book.addEmployee(new Employee("Будников В.С.", 1, 180)));
        System.out.println(book.addEmployee(new Employee("Грачев К.В.", 2, 220)));

        System.out.println("\nСписок всех сотрудников:");
        book.printAllEmployees();

        System.out.println("\nСредняя зарплата: " + book.getAverageSalary());

        System.out.println("\nНалоги (PROPORTIONAL): " + book.calculateTaxes("PROPORTIONAL"));
        System.out.println("Налоги (PROGRESSIVE): " + book.calculateTaxes("PROGRESSIVE"));

        System.out.println("\nИндексация зарплат отдела 1 на 10%:");
        book.indexSalariesByDepartment(1, 10);
        book.printAllEmployees();

        System.out.println("\nПервый сотрудник отдела 2 с зарплатой > 150:");
        book.findFirstEmployeeByDepartmentAndSalary(2, 150);

        System.out.println("\nПервые 3 сотрудника с зарплатой < 200:");
        book.findEmployeesBySalary(200, 3);

        Employee sample = new Employee("Алексеев С.И.", 1, 100);
        System.out.println("\nСотрудник с зарплатой 100 есть в базе: " + book.containsEmployee(sample));

        System.out.println("\nПолучение сотрудника по ID=3:");
        Employee emp = book.getEmployeeById(3);
        if (emp != null) {
            emp.printInfo();
        } else {
            System.out.println("Сотрудник не найден");
        }
    }
    }

