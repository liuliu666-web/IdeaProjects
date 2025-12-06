package Test30;
import java.util.*;
import java.util.stream.Collectors;
class Company {
    private List<Employee> employees = new ArrayList<>();

    // 添加员工
    public void addEmployee(Employee employee) {
        employees.add(employee);
        System.out.println("添加员工: " + employee.getName());
    }

    // 删除员工
    public void removeEmployee(String id) {
        employees.removeIf(emp -> emp.getId().equals(id));
    }

    // 计算所有员工的总工资
    public double calculateTotalSalary() {
        return employees.stream()
                .mapToDouble(Employee::calculateSalary)
                .sum();
    }

    // 按工资从低到高排序显示所有员工信息
    public void displayEmployeesSorted() {
        List<Employee> sortedEmployees = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::calculateSalary))
                .collect(Collectors.toList());

        System.out.println("\n员工信息（按工资升序排列）:");
        System.out.println("========================================");
        sortedEmployees.forEach(emp -> System.out.println(emp.getEmployeeInfo()));
        System.out.println("========================================");
    }

    // 找出工资最高和最低的员工
    public void displaySalaryExtremes() {
        if (employees.isEmpty()) {
            System.out.println("公司没有员工");
            return;
        }

        Employee minSalaryEmp = employees.stream()
                .min(Comparator.comparingDouble(Employee::calculateSalary))
                .orElse(null);

        Employee maxSalaryEmp = employees.stream()
                .max(Comparator.comparingDouble(Employee::calculateSalary))
                .orElse(null);

        System.out.println("\n工资统计:");
        System.out.println("最低工资员工: " + minSalaryEmp.getEmployeeInfo());
        System.out.println("最高工资员工: " + maxSalaryEmp.getEmployeeInfo());
    }
}

