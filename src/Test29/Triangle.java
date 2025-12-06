package Test29;
class Triangle implements Shape {
    private double side1, side2, side3;
    public Triangle(double side1, double side2, double side3) {
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }
    @Override
    public double calculateArea() {
        // 使用海伦公式计算三角形面积
        double p = calculatePerimeter() / 2;
        return Math.sqrt(p * (p - side1) * (p - side2) * (p - side3));
    }
    @Override
    public double calculatePerimeter() {
        return side1 + side2 + side3;
    }
    @Override
    public String getShapeName() {
        return "三角形";
    }
    @Override
    public void displayInfo() {
        System.out.printf("%s: 边长(%.2f,%.2f,%.2f), 面积=%.2f, 周长=%.2f\n",
                getShapeName(), side1, side2, side3, calculateArea(), calculatePerimeter());
    }
}