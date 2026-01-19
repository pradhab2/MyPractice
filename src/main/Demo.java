package main;

interface Computer{
    void code();
}

class Laptop implements Computer{
    public void code(){
        System.out.println("code, compile, run");
    }
}

class Desktop implements Computer{
    public void code(){
        System.out.println("code, compile, run");
    }
}

class Developer{
    public void devAps(Computer lap){
        lap.code();
//        System.out.println("Coding..");
    }
}

public class Demo {
    public static void main(String[] args) {
        Developer balaram= new Developer();
        Computer lap= new Laptop();
        Computer desk = new Desktop();
        balaram.devAps(desk);
    }
}
