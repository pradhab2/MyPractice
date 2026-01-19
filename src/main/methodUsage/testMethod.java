package main.methodUsage;

public class testMethod {
    public static void main(String[] args) {
        testMethod obj = new testMethod();
        obj.helloWrld("female");

    }

    public void helloWrld(String gender){
        String result = gender.equalsIgnoreCase("Male") ? "Hello Sir" : "Hello Madam";

        System.out.println(result);;
    }
}
