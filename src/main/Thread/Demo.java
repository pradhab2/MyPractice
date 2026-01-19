package main.Thread;

class Z {
    void print(){
        System.out.println("I am from Class Z");
    }
}

class A extends Z implements Runnable {
    public void run(){
        print();
        for (int i=1;i<=5; i++){
            try{
                System.out.println(Thread.currentThread().getName()+" Hi");
                Thread.sleep(10);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}

class B implements Runnable{
    public void run(){

        for (int i=1; i<=5; i++){
            try{
            System.out.println(Thread.currentThread().getName()+" Hello");
            Thread.sleep(10);
            }catch (InterruptedException e){
                e.printStackTrace();
            }

        }
    }
}

public class Demo {
    public static void main(String[] args) {
        Runnable obj1=new A();
        Runnable obj2=new B();

        Thread t1=new Thread(obj1);
        Thread t2=new Thread(obj2);
        t1.setName("Thread A");
        t2.setName("Thread B");
        t1.start();
        t2.start();

    }
}
