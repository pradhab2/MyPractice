package main.B;
import main.A.Trip;

public class Holiday {
    public static void main(String[] args) {
        System.out.println(printTripDetails());
    }
    public  static String printTripDetails(){

        Trip trip_1 = new Trip("Eiffel Tower", 2);
        Trip trip_2 = new Trip("Nortel Cathedral", 1);
        Trip trip_3 = new Trip("London Museum", 5);

        return "Trip 1 : location "+trip_1.location+" and number of planned days "+trip_1.noOfPlannedDays+
                " | Trip 2 : location "+trip_2.location+" and number of planned days "+trip_2.noOfPlannedDays+
                " | Trip 3 : location "+trip_3.location+" and number of planned days "+trip_3.noOfPlannedDays;

    }
}
