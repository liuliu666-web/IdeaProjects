package Test29;

public class tests {
    public static void main(String[] args) {
        // 创建不同图形对象
        Shape circle = new Circle(5.0);
        Shape rectangle = new Rectangle(4.0, 6.0);
        Shape triangle = new Triangle(3.0, 4.0, 5.0);

        // 将图形添加到数组
        Shape[] shapes = {circle, rectangle, triangle};

        // 使用多态调用方法
        System.out.println("图形计算系统:");
        System.out.println("============");
        for (Shape shape : shapes) {
            shape.displayInfo();
        }
    }
}