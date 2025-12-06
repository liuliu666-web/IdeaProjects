package Test9;
import java.util.Scanner;
public class NegativeNumberCheck {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("请输入一个数字: ");
            int number = scanner.nextInt();

            if (number < 0) {
                throw new NegativeNumberException("错误：输入的数字 " + number + " 是负数！不允许输入负数。");
            }

            System.out.println("输入正确！你输入的数字是: " + number);

        } catch (NegativeNumberException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("错误：请输入有效的整数！");
        } finally {
            scanner.close();
            System.out.println("程序执行完毕。");
        }
    }
}