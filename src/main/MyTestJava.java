package main;
import java.util.*;

public class MyTestJava {

    public static void main(String[] args) {
//        Person P1 = new Person();
//        P1.name = "Balaram";
//        P1.gender = "Male";
//        P1.age =20;
//        P1.sleep();
        Person P1 = new Person("Balaram", 20, "Male");
        P1.sleep();


//        Person P2 = new Person();
//        P2.name = "Jhon";
//        P2.gender = "Male";
//        P2.age =80;
//        P2.sleep();

        Person P2 = new Person("Jhon", 80, "Male");
        P2.sleep();

//        Person P3 = new Person();
//        P3.name = "Maya";
//        P3.gender = "female";
//        P3.age = 5;
//        P3.sleep();

        Person P3 = new Person("Maya", 20, "Female");
        P3.sleep();

    }

}

class Person{
    String name;
    int age;
    String gender;

    Person(String name,int age, String gender ){
        this.name = name;
        this.age = age;
        this.gender = gender;

    }

    void sleep(){
        if (age < 10) {
            System.out.println(name + " needs 10hrs of sleep, age: " + age + ", gender:" + gender);
        }else if( age >= 10 && age <= 40) {
            System.out.println(name + " needs at least 6hrs of sleep a day, age: " + age+ ", gender:" + gender);
        }else if(age > 40) {
            System.out.println(name + " needs 8hrs of sleep, age: " + age+ ", gender:" + gender);
        }else{
            System.out.println("Invalid age to define the sleep hours, age: " + age+ ", gender:" + gender);
        }
    }
}
