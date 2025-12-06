package Test22;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CharacterCounter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("请输入一个字符串:");
        String input = scanner.nextLine();

        // 统计字符出现次数
        Map<Character, Integer> charCountMap = countCharacters(input);

        // 显示统计结果
        displayCharacterCount(charCountMap);

        scanner.close();
    }

    /**
     * 统计字符串中每个字符的出现次数
     * @param str 输入的字符串
     * @return HashMap，key为字符，value为出现次数
     */
    public static Map<Character, Integer> countCharacters(String str) {
        Map<Character, Integer> charCountMap = new HashMap<>();

        if (str == null || str.isEmpty()) {
            return charCountMap;
        }

        // 遍历字符串中的每个字符
        for (char ch : str.toCharArray()) {
            // 更新字符计数
            charCountMap.put(ch, charCountMap.getOrDefault(ch, 0) + 1);
        }

        return charCountMap;
    }

    /**
     * 显示字符统计结果
     * @param charCountMap 字符统计的HashMap
     */
    public static void displayCharacterCount(Map<Character, Integer> charCountMap) {
        if (charCountMap.isEmpty()) {
            System.out.println("字符串为空，没有字符可统计。");
            return;
        }

        System.out.println("\n字符出现次数统计:");
        System.out.println("+------------+------------+");
        System.out.println("|    字符    |   出现次数  |");
        System.out.println("+------------+------------+");

        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            char ch = entry.getKey();
            int count = entry.getValue();

            // 处理特殊字符的显示
            String displayChar;
            switch (ch) {
                case '\n':
                    displayChar = "\\n (换行)";
                    break;
                case '\t':
                    displayChar = "\\t (制表)";
                    break;
                case ' ':
                    displayChar = "' ' (空格)";
                    break;
                case '\r':
                    displayChar = "\\r (回车)";
                    break;
                default:
                    displayChar = "'" + ch + "'";
            }

            System.out.printf("| %-10s | %-10d |\n", displayChar, count);
        }

        System.out.println("+------------+------------+");
    }
}
