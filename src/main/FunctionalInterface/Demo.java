package FunctionalInterface;

public class Demo {



//Here Addinterface has one and only method which is called functional interface
//    As it has one method it can be implemented using lambda function
    public static void main(String[] args) {


//        AddInterface obj=new AddInterface() {
//            @Override
//            public int add(int a, int b) {
//                return a + b;
//            }
//        };

        AddInterface obj= (i,j) -> (i+j);     // The above implementation can be done in single line

        System.out.println(obj.add(5,6));


    }
}
