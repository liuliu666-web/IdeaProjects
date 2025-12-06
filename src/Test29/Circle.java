package Test29;
class Circle implements Shape {
    private double radius;
    public Circle(double radius) {
        this.radius = radius;
    }
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }
    @Override
    public String getShapeName() {
        return "圆形";
    }
    @Override
    public void displayInfo() {
        System.out.printf("%s: 半径=%.2f, 面积=%.2f, 周长=%.2f\n",
                getShapeName(), radius, calculateArea(), calculatePerimeter());
    }
}
