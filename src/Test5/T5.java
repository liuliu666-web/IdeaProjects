package Test5;
import java.util.Scanner;
public class T5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a=scanner.nextInt();
        if(a%4==0&&a%100!=0||a%400==0) {
            System.out.printf("yes%n");
        }else{
            System.out.printf("no%n");
        }
    }
}