//Timezone convertor
import java.util.*;

public class P6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int Day = sc.nextInt();
        int Hours = sc.nextInt();
        int Minute = sc.nextInt();

        // Add 5 hours and 30 minutes to the given time
        Hours += 5;
        Minute += 30;

        // Handle overflow of minutes
        if (Minute >= 60) {
            Minute -= 60;
            Hours++;  // Increment hours if minutes overflow
        }

        // Handle overflow of hours
        if (Hours >= 24) {
            Hours -= 24;  // Adjust hours within 24-hour format
            Day++;  // Increment day if hours overflow
        }

        // Output the adjusted time
        System.out.println("Day: " + Day + " Hours: " + Hours + " Minute: " + Minute);
    }
}