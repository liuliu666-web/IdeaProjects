package Test7;

import java.util.HashMap;
import java.util.Scanner;

public class BankAccount {
    private String cardNumber;
    private double balance;

    private static HashMap<String, BankAccount> accounts = new HashMap<>();

    public BankAccount(String cardNumber, double initialBalance) {
        this.cardNumber = cardNumber;
        this.balance = initialBalance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("存款金额必须大于0");
            return false;
        }
        this.balance += amount;
        System.out.printf("成功存款 $%.2f。当前余额: $%.2f\n", amount, balance);
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("取款金额必须大于0");
            return false;
        }

        if (amount > balance) {
            System.out.printf("余额不足.当前余额: $%.2f\n", balance);
            return false;
        }

        this.balance -= amount;
        System.out.printf("成功取款 $%.2f。当前余额: $%.2f\n", amount, balance);
        return true;
    }

    public double checkBalance() {
        System.out.printf("卡号: %s\n", cardNumber);
        System.out.printf("当前余额: $%.2f\n", balance);
        return balance;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== 银行账户管理系统 ===");

        while (true) {
            System.out.print("\n请输入您的卡号: ");
            String inputCardNumber = scanner.nextLine();

            BankAccount currentAccount = accounts.get(inputCardNumber);

            if (currentAccount == null) {

                System.out.println("该卡号不存在！");
                System.out.print("是否创建新账户？(y/n): ");
                String createChoice = scanner.nextLine();

                if (createChoice.equalsIgnoreCase("y")) {
                    System.out.print("请输入初始存款金额: ");
                    double initialBalance = scanner.nextDouble();
                    scanner.nextLine();
                    currentAccount = new BankAccount(inputCardNumber, initialBalance);
                    accounts.put(inputCardNumber, currentAccount);
                    System.out.printf("账户创建成功！卡号: %s, 初始余额: $%.2f\n",
                            inputCardNumber, initialBalance);
                } else {
                    System.out.println("程序退出。");
                    break;
                }
            } else {
                System.out.println("卡号验证成功！");
            }

            boolean inAccount = true;
            while (inAccount && currentAccount != null) {
                System.out.println("\n请选择操作:");
                System.out.println("1. 存款");
                System.out.println("2. 取款");
                System.out.println("3. 查看余额");
                System.out.println("4. 退出当前账户");
                System.out.print("请输入选择 (1-4): ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("请输入存款金额: ");
                        double depositAmount = scanner.nextDouble();
                        scanner.nextLine();
                        currentAccount.deposit(depositAmount);
                        break;

                    case 2:
                        System.out.print("请输入取款金额: ");
                        double withdrawAmount = scanner.nextDouble();
                        scanner.nextLine();
                        currentAccount.withdraw(withdrawAmount);
                        break;

                    case 3:
                        currentAccount.checkBalance();
                        break;

                    case 4:
                        System.out.println("退出当前账户。");
                        inAccount = false;
                        break;

                    default:
                        System.out.println("无效选择，请重新输入。");
                }
            }

            System.out.print("\n是否继续使用其他卡号？(y/n): ");
            String continueChoice = scanner.nextLine();
            if (!continueChoice.equalsIgnoreCase("y")) {
                System.out.println("感谢使用银行系统，再见！");
                break;
            }
        }
        scanner.close();
        System.out.println("\n=== 所有账户信息 ===");
        if (accounts.isEmpty()) {
            System.out.println("暂无账户");
        } else {
            for (String cardNum : accounts.keySet()) {
                BankAccount account = accounts.get(cardNum);
                System.out.printf("卡号: %s, 余额: $%.2f\n", cardNum, account.getBalance());
            }
        }
    }
}