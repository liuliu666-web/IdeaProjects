package Test25;
import java.util.concurrent.*;
public class ThreadPoolExample {
    public static void main(String[] args) {
        // 创建固定大小的线程池
        ExecutorService executor = Executors.newFixedThreadPool(5);
        System.out.println("线程池已创建，提交10个任务...");
        // 提交10个任务
        for (int i = 1; i <= 10; i++) {
            final int taskId = i;
            executor.submit(() -> {
                try {
                    System.out.println("任务 " + taskId + " 开始执行，线程: " +
                            Thread.currentThread().getName());
                    // 模拟任务执行时间
                    Thread.sleep(1000);
                    System.out.println("任务 " + taskId + " 执行完成");
                } catch (InterruptedException e) {
                    System.out.println("任务 " + taskId + " 被中断");
                }
            });
        }
        executor.shutdown();// 关闭线程池
        try {// 等待所有任务完成，最多等待10秒
            if (executor.awaitTermination(10, TimeUnit.SECONDS)) {
                System.out.println("\n所有任务已完成");
            } else {
                System.out.println("\n等待超时，强制关闭线程池");
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }
    }
}
