import java.util.Arrays;

public class parta {

    static double calculatebill(int units) {
          double bill = 0;

        if (units <= 100) {
            bill=0;

        } else if (units <= 200) {
            bill = (units - 100) * 2.25;

        } else if (units <= 400) {

            bill = 100 * 2.25 + (units - 200) * 4.50;

        } else {
            bill = 100 * 2.25 + 200 * 4.50 + (units - 400) * 6.00;
        }

        return bill;
    }

    public static void main(String[] args) {

          int[] readings = {80, 150, 350, 500, -20};

         for (int i = 0; i < readings.length; i++) {
              int units = readings[i];

            if (units < 0) {
                 System.out.println(units + " units -> Invalid reading");
            } else {
                 System.out.println(units + " units -> Rs " + calculatebill(units));
            }
        }

        int[] marks = {72, 45, 91, 60, 88, 35, 77};

        int highest = marks[0];
        int lowest = marks[0];
        int max2 = 0;
        int sum = 0;

        for (int i = 0; i < marks.length; i++) {
            sum = sum + marks[i];

            if (marks[i] > highest) {
                 max2 = highest;
                 highest = marks[i];
            } else if (marks[i] > max2 && marks[i] != highest) {
                max2 = marks[i];
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
            }
        }

        double average = (double) sum / marks.length;

        int count = 0;
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] > average) {
                count = count + 1;
            }
        }

        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Above average: " + count);
        System.out.println("Second highest: " + max2);

        // Reverse in place
        int i = 0;
        int j = marks.length - 1;

        while (i < j) {
            int temp = marks[i];
            marks[i] = marks[j];
            marks[j] = temp;
            i++;
            j--;
        }

        System.out.println("Reversed: " + Arrays.toString(marks));
    }
}