package Test6;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class T6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine().replaceAll("\\s+", "");

        Pattern pattern = Pattern.compile("([-+]?\\d*\\.?\\d+)([+\\-*/])([-+]?\\d*\\.?\\d+)");
        Matcher matcher = pattern.matcher(input);

        if (matcher.matches()) {
            double a = Double.parseDouble(matcher.group(1));
            char op = matcher.group(2).charAt(0);
            double b = Double.parseDouble(matcher.group(3));

            switch (op) {
                case '+':
                    System.out.printf("%.2f", a + b);
                    break;
                case '-':
                    System.out.printf("%.2f", a - b);
                    break;
                case '*':
                    System.out.printf("%.2f", a * b);
                    break;
                case '/':
                    if (b == 0) {
                        System.out.print("除数不能为0");
                    } else {
                        System.out.printf("%.2f", a / b);
                    }
                    break;
                default:
                    System.out.println("未知运算符");
                    break;
            }
        } else {
            System.out.println("输入格式错误");
        }
    }
}
