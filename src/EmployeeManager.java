import java.util.ArrayList;
import java.util.List;

public class EmployeeManager {
    private final List<Employee> employees = new ArrayList<>();

    // Add employee if ID is not used.
    public boolean addEmployee(Employee employee) {
        if (findById(employee.getId()) != null) {
            return false;
        }
        employees.add(employee);
        return true;
    }

    // Return a copy to protect internal list.
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    public boolean updateEmployee(int id, String newName, double newSalary) {
        Employee employee = findById(id);
        if (employee == null) {
            return false;
        }
        employee.setName(newName);
        employee.setSalary(newSalary);
        return true;
    }

    public boolean deleteEmployee(int id) {
        Employee employee = findById(id);
        if (employee == null) {
            return false;
        }
        employees.remove(employee);
        return true;
    }

    private Employee findById(int id) {
        for (Employee employee : employees) {
            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }
}
