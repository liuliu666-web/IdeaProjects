package Test14;
import java.util.Scanner;

public class GenericMaxFinder {

    public static <T extends Comparable<T>> T findMax(T[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("数组不能为空或长度为0");
        }

        T max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].compareTo(max) > 0) {
                max = array[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("请输入数组类型 (1-整数, 2-双精度, 3-字符串): ");
        int type = scanner.nextInt();
        scanner.nextLine();

        System.out.print("请输入数组元素个数: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        switch (type) {
            case 1:
                Integer[] intArray = new Integer[n];
                System.out.println("请输入 " + n + " 个整数:");
                for (int i = 0; i < n; i++) {
                    intArray[i] = scanner.nextInt();
                }
                System.out.println("最大值: " + findMax(intArray));
                break;

            case 2:
                Double[] doubleArray = new Double[n];
                System.out.println("请输入 " + n + " 个双精度数:");
                for (int i = 0; i < n; i++) {
                    doubleArray[i] = scanner.nextDouble();
                }
                System.out.println("最大值: " + findMax(doubleArray));
                break;

            case 3:
                String[] stringArray = new String[n];
                System.out.println("请输入 " + n + " 个字符串:");
                for (int i = 0; i < n; i++) {
                    stringArray[i] = scanner.nextLine();
                }
                System.out.println("最大值: " + findMax(stringArray));
                break;

            default:
                System.out.println("不支持的类型");
        }

        scanner.close();
    }
}