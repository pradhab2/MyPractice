package main.Sort;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// Comparable is an interface where we need to implement ComparedTo

//class Student implements Comparable<Student>{
class Student {
    int age;
    String name;

    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student: "+name+" , age: "+age;
    }


//    public int compareTo(Student s) {
//        if (this.age> s.age)
//            return 1;
//        else
//            return -1;
//    }
}

public class Demo {
    public static void main(String[] args) {
        Comparator<Student> com=new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                if (o1.age > o2.age)
                    return 1;
                else
                    return -1;
            }
        };

        List<Student> students=new ArrayList<>();
        students.add(new Student(66, "Hairish"));
        students.add(new Student(97, "Sambhu"));
        students.add(new Student(45, "Raman"));
        students.add(new Student(56, "Radha"));

//        Collections.sort(students) // In case of Comparable implementation
        Collections.sort(students,com);
        for (Student s:students)
            System.out.println(s);
    }
}
