package Test32;
import java.io.*;
import java.util.*;
import java.util.concurrent.*;
public class BankSystem {
    private Map<String, BankAccount> accounts = new ConcurrentHashMap<>();
    private static final String FILE_NAME = "bank_accounts.dat";

    // 创建账户
    public void createAccount(String accountId, String userName, double initialBalance) {
        if (accounts.containsKey(accountId)) {
            System.out.println("账户ID已存在");
            return;
        }
        BankAccount account = new BankAccount(accountId, userName, initialBalance);
        accounts.put(accountId, account);
        System.out.println("创建账户成功: " + account);
    }

    // 存款
    public void deposit(String accountId, double amount) {
        BankAccount account = accounts.get(accountId);
        if (account == null) {
            System.out.println("账户不存在: " + accountId);
            return;
        }
        account.deposit(amount);
    }

    // 取款
    public void withdraw(String accountId, double amount) {
        BankAccount account = accounts.get(accountId);
        if (account == null) {
            System.out.println("账户不存在: " + accountId);
            return;
        }
        account.withdraw(amount);
    }

    // 查询余额
    public void queryBalance(String accountId) {
        BankAccount account = accounts.get(accountId);
        if (account == null) {
            System.out.println("账户不存在: " + accountId);
            return;
        }
        account.queryBalance();
    }

    // 显示所有账户
    public void showAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("暂无账户信息");
            return;
        }

        System.out.println("\n===== 所有账户信息 =====");
        for (BankAccount account : accounts.values()) {
            System.out.println(account);
        }
        System.out.println("=====================\n");
    }

    // 保存到文件
    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(new HashMap<>(accounts));
            System.out.println("账户信息已保存到文件");
        } catch (IOException e) {
            System.out.println("保存文件失败: " + e.getMessage());
        }
    }

    // 从文件读取
    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("文件不存在，将创建新文件");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            accounts = new ConcurrentHashMap<>((Map<String, BankAccount>) ois.readObject());
            System.out.println("从文件成功加载账户信息");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("读取文件失败: " + e.getMessage());
        }
    }

    // 多线程测试
    public void testMultiThreadOperations(String accountId) {
        BankAccount account = accounts.get(accountId);
        if (account == null) {
            System.out.println("测试账户不存在");
            return;
        }

        System.out.println("\n===== 多线程测试: 账户 " + accountId + " =====");

        // 创建线程池
        ExecutorService executor = Executors.newFixedThreadPool(5);

        // 提交多个存款任务
        for (int i = 1; i <= 3; i++) {
            final int threadId = i;
            executor.submit(() -> {
                System.out.println("线程" + threadId + ": 开始存款100");
                account.deposit(100);
                System.out.println("线程" + threadId + ": 存款完成");
            });
        }

        // 提交多个取款任务
        for (int i = 4; i <= 5; i++) {
            final int threadId = i;
            executor.submit(() -> {
                System.out.println("线程" + threadId + ": 开始取款50");
                account.withdraw(50);
                System.out.println("线程" + threadId + ": 取款完成");
            });
        }

        executor.shutdown();
        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
            System.out.println("多线程操作后最终余额:");
            account.queryBalance();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // 主程序
    public static void main(String[] args) {
        BankSystem bank = new BankSystem();
        Scanner scanner = new Scanner(System.in);

        // 从文件加载数据
        bank.loadFromFile();

        while (true) {
            System.out.println("\n===== 银行账户管理系统 =====");
            System.out.println("1. 创建账户");
            System.out.println("2. 存款");
            System.out.println("3. 取款");
            System.out.println("4. 查询余额");
            System.out.println("5. 查看所有账户");
            System.out.println("6. 多线程测试");
            System.out.println("7. 保存数据");
            System.out.println("8. 退出系统");
            System.out.print("请选择操作 (1-8): ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("请输入有效数字");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("输入账户ID: ");
                    String accId = scanner.nextLine();
                    System.out.print("输入用户名: ");
                    String userName = scanner.nextLine();
                    System.out.print("输入初始余额: ");
                    double initBalance = Double.parseDouble(scanner.nextLine());
                    bank.createAccount(accId, userName, initBalance);
                    break;

                case 2:
                    System.out.print("输入账户ID: ");
                    String depositId = scanner.nextLine();
                    System.out.print("输入存款金额: ");
                    double depositAmount = Double.parseDouble(scanner.nextLine());
                    bank.deposit(depositId, depositAmount);
                    break;

                case 3:
                    System.out.print("输入账户ID: ");
                    String withdrawId = scanner.nextLine();
                    System.out.print("输入取款金额: ");
                    double withdrawAmount = Double.parseDouble(scanner.nextLine());
                    bank.withdraw(withdrawId, withdrawAmount);
                    break;

                case 4:
                    System.out.print("输入账户ID: ");
                    String queryId = scanner.nextLine();
                    bank.queryBalance(queryId);
                    break;

                case 5:
                    bank.showAllAccounts();
                    break;

                case 6:
                    System.out.print("输入要测试的账户ID: ");
                    String testId = scanner.nextLine();
                    bank.testMultiThreadOperations(testId);
                    break;

                case 7:
                    bank.saveToFile();
                    break;

                case 8:
                    System.out.print("是否保存数据？(y/n): ");
                    String save = scanner.nextLine();
                    if (save.equalsIgnoreCase("y")) {
                        bank.saveToFile();
                    }
                    System.out.println("退出系统");
                    scanner.close();
                    return;

                default:
                    System.out.println("无效选择，请重新输入");
            }
        }
    }
}