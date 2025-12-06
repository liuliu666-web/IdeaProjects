package Test16;
import java.util.Arrays;
import java.util.Scanner;

public class MergeSortedArrays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("请输入第一个有序数组的长度: ");
        int n1 = scanner.nextInt();
        int[] arr1 = new int[n1];
        System.out.println("请输入第一个有序数组的元素:");
        for (int i = 0; i < n1; i++) {
            arr1[i] = scanner.nextInt();
        }

        System.out.print("请输入第二个有序数组的长度: ");
        int n2 = scanner.nextInt();
        int[] arr2 = new int[n2];
        System.out.println("请输入第二个有序数组的元素:");
        for (int i = 0; i < n2; i++) {
            arr2[i] = scanner.nextInt();
        }

        int[] merged = mergeSortedArrays(arr1, arr2);

        System.out.println("第一个数组: " + Arrays.toString(arr1));
        System.out.println("第二个数组: " + Arrays.toString(arr2));
        System.out.println("合并后的有序数组: " + Arrays.toString(merged));

        scanner.close();
    }

    public static int[] mergeSortedArrays(int[] arr1, int[] arr2) {
        int n1 = arr1.length;
        int n2 = arr2.length;
        int[] result = new int[n1 + n2];

        int i = 0, j = 0, k = 0;

        while (i < n1 && j < n2) {
            if (arr1[i] <= arr2[j]) {
                result[k++] = arr1[i++];
            } else {
                result[k++] = arr2[j++];
            }
        }

        while (i < n1) {
            result[k++] = arr1[i++];
        }

        while (j < n2) {
            result[k++] = arr2[j++];
        }

        return result;
    }
}