package Test24;
import java.io.*;
import java.util.Properties;

public class ConfigFileReader {

    public static void main(String[] args) {
        String configFile = "config.properties";

        try {
            Properties prop = loadProperties(configFile);
            displayProperties(prop);

            // 使用配置文件中的值
            String appName = prop.getProperty("app.name", "DefaultApp");
            int port = Integer.parseInt(prop.getProperty("server.port", "8080"));
            boolean debug = Boolean.parseBoolean(prop.getProperty("debug.mode", "false"));

            System.out.println("\n=== 配置参数使用示例 ===");
            System.out.println("应用名称: " + appName);
            System.out.println("服务器端口: " + port);
            System.out.println("调试模式: " + debug);

        } catch (IOException e) {
            System.out.println("读取配置文件失败: " + e.getMessage());
            // 创建默认配置文件
            createDefaultConfigFile(configFile);
        }
    }

    /**
     * 加载配置文件
     * @param filename 配置文件名
     * @return Properties 对象
     * @throws IOException 如果文件读取失败
     */
    public static Properties loadProperties(String filename) throws IOException {
        Properties prop = new Properties();

        try (InputStream input = new FileInputStream(filename)) {
            prop.load(input);
            System.out.println("成功加载配置文件: " + filename);
        }

        return prop;
    }

    /**
     * 显示配置文件中的所有属性
     * @param prop Properties 对象
     */
    public static void displayProperties(Properties prop) {
        System.out.println("\n=== 配置文件内容 ===");
        System.out.println("共 " + prop.size() + " 个配置项:");
        System.out.println("+------------------------+------------------------+");
        System.out.println("|          Key           |         Value         |");
        System.out.println("+------------------------+------------------------+");

        for (String key : prop.stringPropertyNames()) {
            String value = prop.getProperty(key);
            System.out.printf("| %-22s | %-22s |\n", key, value);
        }

        System.out.println("+------------------------+------------------------+");
    }

    /**
     * 创建默认配置文件
     * @param filename 配置文件名
     */
    public static void createDefaultConfigFile(String filename) {
        Properties prop = new Properties();

        // 设置默认配置
        prop.setProperty("app.name", "MyApplication");
        prop.setProperty("app.version", "1.0.0");
        prop.setProperty("server.host", "localhost");
        prop.setProperty("server.port", "8080");
        prop.setProperty("database.url", "jdbc:mysql://localhost:3306/mydb");
        prop.setProperty("database.username", "root");
        prop.setProperty("database.password", "password");
        prop.setProperty("debug.mode", "false");
        prop.setProperty("log.level", "INFO");
        prop.setProperty("max.connections", "100");
        prop.setProperty("timeout", "30");

        try (OutputStream output = new FileOutputStream(filename)) {
            // 添加注释
            String comments = "# 应用程序配置文件\n" +
                    "# 创建时间: " + new java.util.Date() + "\n" +
                    "# 请根据实际情况修改配置\n";

            prop.store(output, comments);
            System.out.println("已创建默认配置文件: " + filename);
            System.out.println("请修改配置文件后重新运行程序。");

        } catch (IOException e) {
            System.out.println("创建配置文件失败: " + e.getMessage());
        }
    }

    /**
     * 获取配置值，如果不存在则返回默认值
     * @param prop Properties 对象
     * @param key 配置键
     * @param defaultValue 默认值
     * @return 配置值
     */
    public static String getConfigValue(Properties prop, String key, String defaultValue) {
        String value = prop.getProperty(key);
        return (value != null) ? value : defaultValue;
    }

    /**
     * 获取整数配置值
     * @param prop Properties 对象
     * @param key 配置键
     * @param defaultValue 默认值
     * @return 整数配置值
     */
    public static int getIntConfig(Properties prop, String key, int defaultValue) {
        try {
            String value = prop.getProperty(key);
            return (value != null) ? Integer.parseInt(value) : defaultValue;
        } catch (NumberFormatException e) {
            System.out.println("配置项 " + key + " 格式错误，使用默认值: " + defaultValue);
            return defaultValue;
        }
    }

    /**
     * 获取布尔配置值
     * @param prop Properties 对象
     * @param key 配置键
     * @param defaultValue 默认值
     * @return 布尔配置值
     */
    public static boolean getBooleanConfig(Properties prop, String key, boolean defaultValue) {
        String value = prop.getProperty(key);
        if (value == null) {
            return defaultValue;
        }
        return Boolean.parseBoolean(value);
    }
}