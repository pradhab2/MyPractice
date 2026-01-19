package main.methodUsage.InnerClass;

abstract class A {
    public void show() {
        System.out.println("In show A class");
    }
}
//class B extends A{
//    public void show(){
//        System.out.println("In show B class");
//    }
//
//    }


public class innerClass {

    public static void main(String[] args) {
        A obj = new A(){
            public void show(){
        System.out.println("In show new class");
    }
        };

        obj.show();
    }
}
