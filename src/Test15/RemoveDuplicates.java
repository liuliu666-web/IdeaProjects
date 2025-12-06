package Test15;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("请输入数字个数: ");
        int n = scanner.nextInt();

        System.out.println("请输入 " + n + " 个整数:");
        for (int i = 0; i < n; i++) {
            list.add(scanner.nextInt());
        }

        System.out.println("原始列表: " + list);

        // 使用Stream去重
        List<Integer> result = list.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println("去重后的列表: " + result);

        scanner.close();
    }
}
