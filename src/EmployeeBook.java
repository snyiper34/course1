import java.util.Arrays;

public class EmployeeBook {
    private Employee[] employees;
    private int size;

    public EmployeeBook() {
        this.employees = new Employee[10];
        this.size = 0;
    }

    public boolean addEmployee(Employee employee) {
        if (employee == null) {
            System.out.println("Ошибка: передан null сотрудник");
            return false;
        }

        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                size++;
                System.out.println("Сотрудник " + employee.getInitial() + " добавлен в ячейку " + i);
                return true;
            }
        }

        System.out.println("Ошибка: нет свободных мест для сотрудника " + employee.getInitial());
        return false;
    }

    public Employee getEmployeeById(int id) {
        if (id <= 0) {
            System.out.println("Ошибка: ID должен быть положительным числом");
            return null;
        }

        for (Employee employee : employees) {
            if (employee != null && employee.getId() == id) {
                System.out.println("Сотрудник с ID " + id + " найден: " + employee.getInitial());
                return employee;
            }
        }

        System.out.println("Сотрудник с ID " + id + " не найден");
        return null;
    }

    public void printEmployeeById(int id) {
        Employee employee = getEmployeeById(id);
        if (employee != null) {
            System.out.println("=== Полная информация о сотруднике ===");
            System.out.println(employee.toString());
            System.out.println("=== Краткая информация ===");
            employee.printShortInfo();
        } else {
            System.out.println("Не удалось найти сотрудника с ID " + id);
        }
    }

    public void printAllEmployeeIds() {
        System.out.println("=== Все ID Сотрудников ===");
        boolean hasEmployees = false;

        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println("ID: " + employee.getId() + " - " + employee.getInitial());
                hasEmployees = true;
            }
        }

        if (!hasEmployees) {
            System.out.println("Нет сотрудников в хранилище");
        }
    }

    public void printEmptySlots() {
        System.out.println("=== Свободные ячейки ===");
        boolean hasEmptySlots = false;

        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                System.out.println("Ячейка " + i + ": свободна");
                hasEmptySlots = true;
            }
        }

        if (!hasEmptySlots) {
            System.out.println("Нет свободных ячеек");
        }
    }

    public void printAllSlots() {
        System.out.println("=== Все ячейки массива ===");
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null) {
                System.out.println("Ячейка " + i + ": " + employees[i].toString());
            } else {
                System.out.println("Ячейка " + i + ": [Пусто]");
            }
        }
    }

    public int getEmptySlotsCount() {
        int count = 0;
        for (Employee employee : employees) {
            if (employee == null) {
                count++;
            }
        }
        return count;
    }

    public void printAllEmployees() {
        System.out.println("=== Все сотрудники ===");
        boolean hasEmployees = false;
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee.toString());
                hasEmployees = true;
            }
        }
        if (!hasEmployees) {
            System.out.println("Нет сотрудников");
        }
    }

    public double calculateAverageSalary() {
        if (size == 0) {
            return 0;
        }
        double totalSalary = 0;
        int count = 0;
        for (int i = 0; i < employees.length && employees[i] != null; i++) {
            totalSalary += employees[i].getSalary();
            count++;
        }
        return count > 0 ? totalSalary / count : 0;
    }

    public void calculateTaxes(String taxType){
        System.out.println("=== Расчет налогов (" + taxType + ") ===");
        switch (taxType.toUpperCase()){
            case "PROPORTIONAL":
                calculateProportionalTax();
                break;
            case "PROGRESSIVE":
                calculateProgressiveTax();
                break;
            default:
                System.out.println("Неизвестный тип расчета: " + taxType);
        }
    }

    private void calculateProportionalTax(){
        for (Employee employee : employees){
            if (employee != null){
                double tax = employee.getSalary() * 0.13;
                System.out.printf("%s: зарплата=%.2f, налог=%.2f%n",
                        employee.getInitial(), employee.getSalary(), tax);
            }
        }
    }

    private void calculateProgressiveTax(){
        for (Employee employee : employees){
            if (employee != null){
                double salary = employee.getSalary();
                double taxRate;

                if (salary <= 150){
                    taxRate = 0.13;
                }
                else if (salary <= 350){
                    taxRate = 0.17;
                }
                else {
                    taxRate = 0.21;
                }
                double tax = salary * taxRate;
                System.out.printf("%s: зарплата=%.2f, налог=%.2f (ставка %.0f%%)%n",
                        employee.getInitial(), salary, tax, taxRate * 100);
            }
        }
    }

    public void indexDepartmentSalary(int department, double percentage){
        if (department < 1 || department > 5){
            System.out.println("Ошибка: отдел должен быть от 1 до 5");
            return;
        }
        String deptName = getDepartmentName(department);
        System.out.printf("=== Индексация зарплат отдела %d (%s) на %.1f%% ===%n",
                department, deptName, percentage);

        boolean found = false;
        for (Employee employee : employees) {
            if (employee != null && getDepartmentNumber(employee.getDepartment()) == department) {
                double oldSalary = employee.getSalary();
                employee.setSalary(oldSalary * (1 + percentage / 100));
                System.out.printf("%s: %.2f -> %.2f%n",
                        employee.getInitial(), oldSalary, employee.getSalary());
                found = true;
            }
        }

        if (!found) {
            System.out.println("В отделе " + department + " нет сотрудников");
        }
    }

    private String getDepartmentName(int department) {
        switch (department) {
            case 1: return "IT";
            case 2: return "HR";
            case 3: return "Finance";
            case 4: return "Marketing";
            case 5: return "Sales";
            default: return "Unknown";
        }
    }

    private int getDepartmentNumber(String department) {
        switch (department.toUpperCase()) {
            case "IT": return 1;
            case "HR": return 2;
            case "FINANCE": return 3;
            case "MARKETING": return 4;
            case "SALES": return 5;
            default: return -1;
        }
    }

    public void findFirstEmployeeWithSalaryAbove(int department, double minSalary) {
        if (department < 1 || department > 5) {
            System.out.println("Ошибка: отдел должен быть от 1 до 5");
            return;
        }

        System.out.printf("=== Поиск в отделе %d с зарплатой > %.2f ===%n", department, minSalary);

        boolean found = false;
        for (int i = 0; i < employees.length; i++) {
            Employee employee = employees[i];
            if (employee != null &&
                    getDepartmentNumber(employee.getDepartment()) == department &&
                    employee.getSalary() > minSalary) {

                System.out.print("Найден сотрудник (порядковый номер " + (i + 1) + "): ");
                employee.printShortInfo();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Сотрудник не найден");
        }
    }

    public void findEmployeesWithSalaryBelow(double wage, int employeeNumber) {
        System.out.printf("=== Первые %d сотрудников с зарплатой < %.2f ===%n", employeeNumber, wage);

        int count = 0;
        int index = 0;

        while (index < employees.length && count < employeeNumber) {
            Employee employee = employees[index];
            if (employee != null && employee.getSalary() < wage) {
                System.out.print((count + 1) + ": ");
                employee.printShortInfo();
                count++;
            }
            index++;

            if (count >= employeeNumber) {
                break;
            }
        }

        if (count == 0) {
            System.out.println("Сотрудники не найдены");
        } else {
            System.out.println("Найдено сотрудников: " + count);
        }
    }

    public boolean containsEmployeeBySalary(Employee targetEmployee) {
        if (targetEmployee == null) return false;

        System.out.printf("=== Поиск сотрудника с зарплатой %.2f ===%n", targetEmployee.getSalary());

        for (Employee employee : employees) {
            if (employee != null && employee.equals(targetEmployee)) {
                System.out.println("Сотрудник найден: " + employee);
                return true;
            }
        }

        System.out.println("Сотрудник не найден");
        return false;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return employees.length;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size >= employees.length;
    }
    // Добавляем этот метод в класс EmployeeBook
    public double calculateTotalSalary() {
        double total = 0;
        for (Employee employee : employees) {
            if (employee != null) {
                total += employee.getSalary();
            }
        }
        return total;
    }
}