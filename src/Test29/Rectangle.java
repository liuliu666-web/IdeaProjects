package Test29;
class Rectangle implements Shape {
    private double length;
    private double width;
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    @Override
    public double calculateArea() {
        return length * width;
    }
    @Override
    public double calculatePerimeter() {
        return 2 * (length + width);
    }
    @Override
    public String getShapeName() {
        return "矩形";
    }
    @Override
    public void displayInfo() {
        System.out.printf("%s: 长=%.2f, 宽=%.2f, 面积=%.2f, 周长=%.2f\n",
                getShapeName(), length, width, calculateArea(), calculatePerimeter());
    }
}

