public class Main {
    public static void main(String[] args) {
        EmployeeBook employeeBook = new EmployeeBook();

        System.out.println("1. Добавление 11 Сотрудников:");
        System.out.println("===============================");

        for (int i = 1; i <= 11; i++) {
            String initial = "СОТ" + i;
            String department;
            double salary;

            switch (i % 5) {
                case 0: department = "IT"; salary = 500 + i * 10; break;
                case 1: department = "HR"; salary = 300 + i * 8; break;
                case 2: department = "Finance"; salary = 450 + i * 12; break;
                case 3: department = "Marketing"; salary = 400 + i * 9; break;
                default: department = "Sales"; salary = 350 + i * 7; break;
            }

            Employee employee = new Employee(initial, department, salary);
            boolean result = employeeBook.addEmployee(employee);
            System.out.println("Попытка " + i + ": " + (result ? "Успех" : "Неудача"));
        }

        System.out.println("\n2. Информация о хранилище:");
        System.out.println("==========================");
        System.out.println("Текущий размер: " + employeeBook.getSize());
        System.out.println("Вместимость: " + employeeBook.getCapacity());
        System.out.println("Свободных ячеек: " + employeeBook.getEmptySlotsCount());
        System.out.println("Пустое: " + employeeBook.isEmpty());
        System.out.println("Заполнено: " + employeeBook.isFull());

        System.out.println("\n3. Все ячейки массива:");
        System.out.println("======================");
        employeeBook.printAllSlots();

        System.out.println("\n4. Все сотрудники:");
        System.out.println("==================");
        employeeBook.printAllEmployees();

        System.out.println("\n5. Все ID Сотрудников:");
        System.out.println("======================");
        employeeBook.printAllEmployeeIds();

        System.out.println("\n6. Поиск сотрудников по ID:");
        System.out.println("===========================");
        employeeBook.printEmployeeById(1);
        employeeBook.printEmployeeById(5);
        employeeBook.printEmployeeById(99);

        System.out.println("\n7. Финансовая информация:");
        System.out.println("=========================");
        System.out.printf("Общая сумма зарплат: %.2f%n", employeeBook.calculateTotalSalary());
        System.out.printf("Средняя зарплата: %.2f%n", employeeBook.calculateAverageSalary());

        System.out.println("\n8. Расчет налогов:");
        System.out.println("==================");
        employeeBook.calculateTaxes("PROPORTIONAL");

        System.out.println("\n--- Прогрессивный налог ---");
        employeeBook.calculateTaxes("PROGRESSIVE");

        System.out.println("\n9. Индефикация зарплат отдела:");
        System.out.println("=============================");
        employeeBook.indexDepartmentSalary(1, 10.0);
        employeeBook.indexDepartmentSalary(3, 5.0);

        System.out.println("\n10. Поиск сотрудников с зарплатой выше указанной:");
        System.out.println("=================================================");
        employeeBook.findFirstEmployeeWithSalaryAbove(1, 450.0);
        employeeBook.findFirstEmployeeWithSalaryAbove(2, 400.0);

        System.out.println("\n11. Поиск сотрудников с зарплатой ниже указанной:");
        System.out.println("=================================================");
        employeeBook.findEmployeesWithSalaryBelow(400.0, 3);

        System.out.println("\n12. Проверка наличие сотрудника (Бухгалтерская):");
        System.out.println("================================================");
        Employee testEmployee1 = new Employee("Тест", "Test", 350.0);
        Employee testEmployee2 = new Employee("Тест2", "Test2", 450.0);
        System.out.println("Есть ли сотрудник с зарплатой 350.0: " +
                employeeBook.containsEmployeeBySalary(testEmployee1));
        System.out.println("Есть ли сотрудник с зарплатой 450.0: " +
                employeeBook.containsEmployeeBySalary(testEmployee2));

        System.out.println("\n13. Свободные ячейки:");
        System.out.println("======================");
        employeeBook.printEmptySlots();

        System.out.println("Текущий размер: " + employeeBook.getSize());
        System.out.println("Свободных ячеек: " + employeeBook.getEmptySlotsCount());

    }
}