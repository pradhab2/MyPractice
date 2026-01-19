package main.methodUsage;

public class FlowControl {
    public static void main(String[] args) {
        int[] myAry = {2,4,6,8,0};
//        for(int i=0; i<10; i++){
//            System.out.println(i);
//        }
        for(int i:myAry){
            System.out.println(i);
        }
    }
}
