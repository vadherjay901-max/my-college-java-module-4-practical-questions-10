class MyThread extends Thread {
    public void run() {
        try {
            int a = 10;
            int b = 0;

            int result = a / b;

            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Exception handled: " + e);
        }

        System.out.println("Thread is running successfully.");
    }
}

public class m4q10 {
    public static void main(String[] args) {
        MyThread t = new MyThread();
        t.start();
    }
}