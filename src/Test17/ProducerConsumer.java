package Test17;
import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumer {
    private static final int MAX_SIZE = 5;
    private static final Queue<Integer> buffer = new LinkedList<>();

    public static void main(String[] args) {
        // 使用匿名内部类
        Thread producer = new Thread(new Runnable() {
            private int item = 0;

            public void run() {
                try {
                    while (true) {
                        synchronized (buffer) {
                            while (buffer.size() == MAX_SIZE) {
                                System.out.println("缓冲区满，生产者等待...");
                                buffer.wait();
                            }

                            item++;
                            buffer.offer(item);
                            System.out.println("生产: " + item + " | 缓冲区: " + buffer.size());

                            buffer.notifyAll();
                        }
                        Thread.sleep(1000);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        Thread consumer = new Thread(new Runnable() {
            public void run() {
                try {
                    while (true) {
                        synchronized (buffer) {
                            while (buffer.isEmpty()) {
                                System.out.println("缓冲区空，消费者等待...");
                                buffer.wait();
                            }

                            int item = buffer.poll();
                            System.out.println("消费: " + item + " | 缓冲区: " + buffer.size());

                            buffer.notifyAll();
                        }
                        Thread.sleep(1500);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        producer.start();
        consumer.start();
    }
}