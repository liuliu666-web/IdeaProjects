package Test20;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class WordCounter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("请输入要统计的文件路径：");
        String filePath = scanner.nextLine();

        try {
            int wordCount = countWordsInFile(filePath);
            System.out.println("文件 \"" + filePath + "\" 中的单词数量为: " + wordCount);
        } catch (IOException e) {
            System.out.println("读取文件时出错: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    /**
     * 统计文件中单词数量
     * @param filePath 文件路径
     * @return 单词数量
     * @throws IOException 如果文件读取失败
     */
    public static int countWordsInFile(String filePath) throws IOException {
        int wordCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                wordCount += countWordsInLine(line);
            }
        }

        return wordCount;
    }

    /**
     * 统计一行中的单词数量
     * @param line 文本行
     * @return 单词数量
     */
    private static int countWordsInLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            return 0;
        }

        // 使用正则表达式分割单词
        // \s+ 匹配一个或多个空白字符（空格、制表符、换行等）
        String[] words = line.trim().split("\\s+");

        // 过滤掉空字符串
        int count = 0;
        for (String word : words) {
            if (!word.trim().isEmpty()) {
                count++;
            }
        }

        return count;
    }
}
