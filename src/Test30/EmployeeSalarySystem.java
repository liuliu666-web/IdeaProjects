package Test30;
public class EmployeeSalarySystem {
    public static void main(String[] args) {
        Company company = new Company();
        // 创建不同类型的员工
        Employee emp1 = new FullTimeEmployee("001", "张三", 8000, 2000);
        Employee emp2 = new PartTimeEmployee("002", "李四", 50, 120);
        Employee emp3 = new SalesEmployee("003", "王五", 5000, 100000);
        Employee emp4 = new FullTimeEmployee("004", "赵六", 7000, 1500);
        Employee emp5 = new SalesEmployee("005", "孙七", 6000, 80000);
        // 添加员工到公司
        company.addEmployee(emp1);
        company.addEmployee(emp2);
        company.addEmployee(emp3);
        company.addEmployee(emp4);
        company.addEmployee(emp5);
        // 计算总工资
        double totalSalary = company.calculateTotalSalary();
        System.out.printf("\n公司总工资支出: %.2f\n", totalSalary);
        // 按工资排序显示员工信息
        company.displayEmployeesSorted();
        // 显示工资最高和最低的员工
        company.displaySalaryExtremes();
        // 演示删除员工
        System.out.println("\n删除ID为002的员工后:");
        company.removeEmployee("002");
        company.displayEmployeesSorted();
    }
}
