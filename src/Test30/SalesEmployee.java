package Test30;
class SalesEmployee extends Employee {
    private double salesAmount;
    public SalesEmployee(String id, String name, double baseSalary, double salesAmount) {
        super(id, name, baseSalary);
        this.salesAmount = salesAmount;
    }
    @Override
    public double calculateSalary() {
        return baseSalary + salesAmount * 0.05;
    }
    @Override
    public String getEmployeeInfo() {
        return String.format("%s, 类型: 销售, 销售额: %.2f, 提成: %.2f",
                super.getEmployeeInfo(), salesAmount, salesAmount * 0.05);
    }
}