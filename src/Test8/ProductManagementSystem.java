package Test8;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductManagementSystem {
    static class Product {
        private int id;
        private String name;
        private double price;

        public Product(int id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public double getPrice() { return price; }

        @Override
        public String toString() {
            return "ID: " + id + ", 名称: " + name + ", 价格: ¥" + price;
        }
    }

    private static List<Product> productList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void addProduct() {
        System.out.println("\n=== 添加商品 ===");
        System.out.print("请输入商品ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Product p : productList) {
            if (p.getId() == id) {
                System.out.println("错误：商品ID已存在！");
                return;
            }
        }

        System.out.print("请输入商品名称: ");
        String name = scanner.nextLine();

        System.out.print("请输入商品价格: ");
        double price = scanner.nextDouble();

        Product product = new Product(id, name, price);
        productList.add(product);
        System.out.println("商品添加成功！");
    }

    public static void displayAllProducts() {
        System.out.println("\n=== 所有商品 ===");
        if (productList.isEmpty()) {
            System.out.println("暂无商品");
            return;
        }

        for (int i = 0; i < productList.size(); i++) {
            System.out.println((i + 1) + ". " + productList.get(i));
        }
    }

    public static void searchProductById() {
        System.out.println("\n=== 按ID查询 ===");
        System.out.print("请输入商品ID: ");
        int id = scanner.nextInt();

        for (Product product : productList) {
            if (product.getId() == id) {
                System.out.println("查询结果: " + product);
                return;
            }
        }
        System.out.println("未找到ID为 " + id + " 的商品");
    }

    public static void searchProductByName() {
        System.out.println("\n=== 按名称查询 ===");
        scanner.nextLine(); // 清除换行符
        System.out.print("请输入商品名称: ");
        String name = scanner.nextLine();

        boolean found = false;
        for (Product product : productList) {
            if (product.getName().contains(name)) {
                System.out.println("查询结果: " + product);
                found = true;
            }
        }

        if (!found) {
            System.out.println("未找到包含 \"" + name + "\" 的商品");
        }
    }

    public static void showMenu() {
        System.out.println("\n========== 商品管理系统 ==========");
        System.out.println("1. 添加商品");
        System.out.println("2. 显示所有商品");
        System.out.println("3. 按ID查询商品");
        System.out.println("4. 按名称查询商品");
        System.out.println("5. 退出系统");
        System.out.print("请选择操作(1-5): ");
    }

    public static void initSampleData() {
        productList.add(new Product(101, "苹果手机", 5999.0));
        productList.add(new Product(102, "华为笔记本", 6999.0));
        productList.add(new Product(103, "小米耳机", 299.0));
    }

    public static void main(String[] args) {

        initSampleData();

        System.out.println("欢迎使用商品管理系统！");

        while (true) {
            showMenu();
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    displayAllProducts();
                    break;
                case 3:
                    searchProductById();
                    break;
                case 4:
                    searchProductByName();
                    break;
                case 5:
                    System.out.println("感谢使用，再见！");
                    scanner.close();
                    return;
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }
}