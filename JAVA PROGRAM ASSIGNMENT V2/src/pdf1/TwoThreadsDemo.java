package pdf1;

class Number1to5 extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread1: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("erroe" + e);
            }
        }
    }
}

class Number5to1 extends Thread {
    public void run() {
        for (int i = 5; i >= 1; i--) {
            System.out.println("Thread2: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("erroe" + e);
            }
        }
    }
}

public class TwoThreadsDemo {
    public static void main(String[] args) {
        Number1to5 t1 = new Number1to5();
        Number5to1 t2 = new Number5to1();

        t1.start();
        t2.start();
    }
}
