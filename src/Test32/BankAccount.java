package Test32;
import java.io.*;
import java.util.*;
import java.util.concurrent.*;

class BankAccount implements Serializable {
    private String accountId;
    private String userName;
    private double balance;

    public BankAccount(String accountId, String userName, double initialBalance) {
        this.accountId = accountId;
        this.userName = userName;
        this.balance = initialBalance;
    }

    public String getAccountId() { return accountId; }
    public String getUserName() { return userName; }
    public double getBalance() { return balance; }

    // 存款（同步方法保证线程安全）
    public synchronized void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("存款成功: 账户 " + accountId + " 存入 " + amount + "，余额: " + balance);
        } else {
            System.out.println("存款金额必须大于0");
        }
    }

    // 取款（同步方法保证线程安全）
    public synchronized void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("取款金额必须大于0");
        } else if (amount > balance) {
            System.out.println("余额不足，取款失败: 账户 " + accountId + " 余额 " + balance + "，请求取款 " + amount);
        } else {
            balance -= amount;
            System.out.println("取款成功: 账户 " + accountId + " 取出 " + amount + "，余额: " + balance);
        }
    }

    // 查询余额（同步方法）
    public synchronized void queryBalance() {
        System.out.println("账户 " + accountId + " 余额: " + balance);
    }

    @Override
    public String toString() {
        return String.format("账户ID: %s, 用户名: %s, 余额: %.2f", accountId, userName, balance);
    }
}