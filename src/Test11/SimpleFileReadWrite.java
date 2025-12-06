package Test11;
import java.io.*;
import java.util.Scanner;

public class SimpleFileReadWrite {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String fileName = "output.txt";

        System.out.println("请输入要保存到文件的内容：");
        String content = scanner.nextLine();

        try {
            FileWriter writer = new FileWriter(fileName);
            writer.write(content);
            writer.close();
            System.out.println("内容已保存到文件: " + fileName);

            System.out.println("\n从文件中读取的内容：");
            FileReader reader = new FileReader(fileName);
            BufferedReader bufferedReader = new BufferedReader(reader);

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }

            bufferedReader.close();
            reader.close();

        } catch (IOException e) {
            System.out.println("发生错误: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}