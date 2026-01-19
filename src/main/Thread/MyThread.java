package main.Thread;
import java.lang.Runnable;

public class MyThread implements Runnable{

    @Override
//    public synchronized void run() {         // Synchronized method
//        for (int i=0; i<3; i++){
//            System.out.println("Thread: "+ Thread.currentThread().getName() + ", value of i:"+i);
//        }
//    }
    public  void run() {
        synchronized (this) {               // Synchronized block
            for (int i = 0; i < 3; i++) {
                System.out.println("Thread: " + Thread.currentThread().getName() + ", value of i:" + i);
            }
        }
    }

    public static void main(String[] args) {
        MyThread obj =new MyThread();
        Thread t1 = new Thread(obj);
        t1.setName("A");
        Thread t2 = new Thread(obj);
        t2.setName("B");
        Thread t3 = new Thread(obj);
        t3.setName("C");

        t1.start();
        t2.start();
        t3.start();
    }
}


