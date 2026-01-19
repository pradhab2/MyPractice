package main.Thread;

public class ThreadWait implements Runnable{

//    Runnable task = () -> {
    @Override
    public void run(){
        System.out.println("Thread"+ Thread.currentThread().getName()+" is started..");
        synchronized (this) {
            try {
                Thread.sleep(10000);
                synchronized (this){
                    this.notifyAll();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    };

    public void letsWait() throws InterruptedException {
        System.out.println(Thread.currentThread().getName()+ " is waiting..");
        synchronized (this){
            wait();
        }
        System.out.println(Thread.currentThread().getName()+ " Thread wakeup");
    }


    public static void main(String[] args) throws InterruptedException {
        ThreadWait obj= new ThreadWait();

        Thread t1= new Thread(obj);
        t1.setName("A");

        t1.start();
        obj.letsWait();

    }
}
