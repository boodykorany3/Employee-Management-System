import java.util.List;
import java.util.Scanner;

public class EmployeeConsoleApp {
    private final EmployeeManager employeeManager = new EmployeeManager();
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewAllEmployees();
                    break;
                case 3:
                    updateEmployee();
                    break;
                case 4:
                    deleteEmployee();
                    break;
                case 5:
                    running = false;
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }

            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("===== Employee Management System =====");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Update Employee");
        System.out.println("4. Delete Employee");
        System.out.println("5. Exit");
    }

    private void addEmployee() {
        int id = readInt("Enter employee ID: ");
        String name = readNonEmptyString("Enter employee name: ");
        double salary = readNonNegativeDouble("Enter employee salary: ");

        Employee employee = new Employee(id, name, salary);
        boolean added = employeeManager.addEmployee(employee);

        if (added) {
            System.out.println("Employee added successfully.");
        } else {
            System.out.println("Employee ID already exists.");
        }
    }

    private void viewAllEmployees() {
        List<Employee> employees = employeeManager.getAllEmployees();

        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println("----- Employees -----");
        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }

    private void updateEmployee() {
        int id = readInt("Enter employee ID to update: ");
        String newName = readNonEmptyString("Enter new name: ");
        double newSalary = readNonNegativeDouble("Enter new salary: ");

        boolean updated = employeeManager.updateEmployee(id, newName, newSalary);

        if (updated) {
            System.out.println("Employee updated successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    private void deleteEmployee() {
        int id = readInt("Enter employee ID to delete: ");
        boolean deleted = employeeManager.deleteEmployee(id);

        if (deleted) {
            System.out.println("Employee deleted successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    // Read integer input safely.
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    // Read salary as a non-negative double.
    private double readNonNegativeDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine();

            try {
                double parsed = Double.parseDouble(value);
                if (parsed < 0) {
                    System.out.println("Salary cannot be negative.");
                    continue;
                }
                return parsed;
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Value cannot be empty.");
        }
    }
}
