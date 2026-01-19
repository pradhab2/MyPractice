package main;

/*Logic:
Step 1: If the year is evenly divisible by 4, go to Step2. Otherwise go to Step5
Step 2: If the year is evenly divisible by 100, go to Step3. Otherwise go to Step4
Step 3: If the year is evenly divisible by 400, go to Step4. Otherwise go to Step5
Step 4: The year is a leap year(366 days)
Step 5: The year is a  NOT a leap year
 */


public class IsLeapYear {
    public static void main(String[] args) {
        int userInput = 2048;
        IsLeapYear ilpyr=new IsLeapYear();

        System.out.println(ilpyr.isLeapYear(2048));
    }
    public   boolean isLeapYear(int inp){
        boolean stp1Res = inp%4 == 0;         // Step 1
        boolean stp2Res = inp%100 != 0;   // Step 2
        boolean stp3Res = (inp%100 == 0 && inp%400 == 0); // Step 3
        return stp1Res && (stp2Res || stp3Res);

    }

}
