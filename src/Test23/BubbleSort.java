package Test23;
import java.util.Scanner;

public class BubbleSort{

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 输入提示
        System.out.print("请输入整数数组（空格分隔）：");
        String input = scanner.nextLine();

        // 解析输入
        String[] parts = input.split(" ");
        int[] numbers = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            numbers[i] = Integer.parseInt(parts[i]);
        }

        // 冒泡排序
        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = 0; j < numbers.length - 1 - i; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }

        // 输出结果
        System.out.print("升序排列：");
        for (int num : numbers) {
            System.out.print(num + " ");
        }

        scanner.close();
    }
}