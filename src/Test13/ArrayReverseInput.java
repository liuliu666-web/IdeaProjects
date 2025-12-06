package Test13;
import java.util.*;
import java.util.stream.Collectors;

public class ArrayReverseInput {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("请输入数组元素个数: ");
        int n = scanner.nextInt();

        List<Integer> list = new ArrayList<>();

        System.out.println("请输入 " + n + " 个整数:");
        for (int i = 0; i < n; i++) {
            list.add(scanner.nextInt());
        }

        System.out.println("\n原始数组: " + list);

        Collections.reverse(list);
        System.out.println("逆序后: " + list);

        scanner.close();
    }
}