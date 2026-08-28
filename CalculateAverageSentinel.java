 import java.util.Scanner;

public class CalculateAverageSentinel {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int total = 0;
        int grade;
        int counter = 0;

        System.out.println("Enter grades (-1 to stop):");

        grade = input.nextInt();

        while (grade != -1) {

            total = total + grade;
            counter = counter + 1;

            grade = input.nextInt();
        }

        if (counter != 0) {
         
            float average = (float) total / counter;

            System.out.println("\nTotal grades: " + total);
         
            System.out.printf("Average: %.2f\n", average);
        } 
         
        else {
         
            System.out.println("No grades entered.");
         
        }
    }
}
    

