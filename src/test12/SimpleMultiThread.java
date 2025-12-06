package test12;

public class SimpleMultiThread {

    static class NumberThread extends Thread {
        @Override
        public void run() {
            for (int i = 1; i <= 10; i++) {
                System.out.println("数字线程: " + i);
                try {
                    Thread.sleep(100); // 短暂休眠，让输出更清晰
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    static class LetterThread extends Thread {
        @Override
        public void run() {
            for (char c = 'A'; c <= 'J'; c++) {
                System.out.println("字母线程: " + c);
                try {
                    Thread.sleep(100); // 短暂休眠，让输出更清晰
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        Thread numberThread = new NumberThread();
        Thread letterThread = new LetterThread();

        numberThread.start();
        letterThread.start();
    }
}