package Test27;
import java.util.*;
public class TreeSetSort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一组整数，用空格分隔：");
        String input = scanner.nextLine();
        // 创建 TreeSet
        TreeSet<Integer> treeSet = new TreeSet<>();
        // 解析输入并添加到 TreeSet
        String[] numbers = input.split(" ");
        for (String numStr : numbers) {
            try {
                int number = Integer.parseInt(numStr);
                treeSet.add(number);
            } catch (NumberFormatException e) {
                // 忽略无效输入
            }
        }
        // 使用迭代器输出排序结果
        System.out.println("升序排列结果：");
        Iterator<Integer> iterator = treeSet.iterator();
        while (iterator.hasNext()) {
            System.out.print(iterator.next());
            if (iterator.hasNext()) {
                System.out.print(" ");
            }
        }
        scanner.close();
    }
}