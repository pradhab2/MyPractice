package main.Thread;

public class SynchronizedCounter {
    int counter;
    public synchronized void bookTicket(){
        if (counter > 0) {
            counter--;
            System.out.println("Available seat:" + counter + ", Thread:" + Thread.currentThread().getName());
        }
        else{
            System.out.println("Sorry! No seats available:" + counter + ", Thread:" + Thread.currentThread().getName());
        }
    }

    public int getCounter() {
        return counter;
    }

    public synchronized void setCounter(int counter) {
        this.counter = counter;
    }

    public static void main(String[] args) {
        SynchronizedCounter obj = new SynchronizedCounter();
        obj.setCounter(10);
        Thread t1= new Thread(() -> {
            for (int i = 0; i < 4; i++) {
                obj.bookTicket();
            }
        } );
        Thread t2= new Thread(() -> {
            for (int i = 0; i < 4; i++) {
                obj.bookTicket();
            }
        });
        Thread t3= new Thread(() -> {
            for (int i = 0; i < 4; i++) {
                obj.bookTicket();
            }
        });


            t1.start();
            t2.start();
            t3.start();
        }
    }
