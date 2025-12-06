package Test30;

class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public PartTimeEmployee(String id, String name, double hourlyRate, double hoursWorked) {
        super(id, name, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public String getEmployeeInfo() {
        return String.format("%s, 类型: 兼职, 时薪: %.2f, 工作小时: %.2f",
                super.getEmployeeInfo(), hourlyRate, hoursWorked);
    }
}

