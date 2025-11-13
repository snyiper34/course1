import java.util.Objects;

public class Employee {
    private String initial;
    private String department;
    private double salary;
    private int id;
    private static int employeeCount = 0;

    public Employee(String initial, String department, double salary) {
        this.initial = initial;
        this.department = department;
        this.salary = salary;
        this.id = ++employeeCount;
    }

    public String getInitial() {
        return initial;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public int getId() {
        return id;
    }

    public static int getEmployeeCount() {
        return employeeCount;
    }

    public void setDepartment(String department) {
        if (department != null && !department.trim().isEmpty()) {
            this.department = department;
        } else {
            System.out.println("Ошибка: нет названия отдела");
        }
    }

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Ошибка: зарплата не может быть отрицательной");
        }
    }

    public void printShortInfo() {
        System.out.println("Инициалы: " + initial + ", Зарплата: " + salary);
    }

    @Override
    public String toString() {
        return String.format("Employee[ID=%d, Initials=%s, Department=%s, Salary=%.2f]",
                id, initial, department, salary);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        Employee other = (Employee) o;

        return Double.compare(this.salary, other.salary) == 0;
    }
}