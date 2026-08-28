import java.util.Scanner;

public class GradeBook {

    private String courseName;

    int countA = 0;
    int countB = 0;
    int countC = 0;
    int countD = 0;
    int countF = 0;

    
    public GradeBook(String name) {
        
        courseName = name;
        
    }

  
    public String getCourseName() {
        
        return courseName;
        
    }

  
    public void processGrades() {

        Scanner input = new Scanner(System.in);

        int grade;
        int total = 0;
        int counter = 0;

        System.out.println("Enter grades (-1 to stop):");
        
        grade = input.nextInt();

        while (grade != -1) {

            if (grade < 0 || grade > 100) {
                
                System.out.println("Invalid grade!");
                
                grade = input.nextInt();
                
                continue;
                
            }

            total = total + grade;
            
            counter++;

            frequencyCounter(grade);

            grade = input.nextInt();
            
        }

        if (counter != 0) {
            
            double average = (double) total / counter;

            System.out.println("\nCourse: " + getCourseName());
            System.out.println("Total Students: " + counter);
            System.out.printf("Average: %.2f\n", average);

            System.out.println("\nGrade Distribution:");
            System.out.println("A: " + countA);
            System.out.println("B: " + countB);
            System.out.println("C: " + countC);
            System.out.println("D: " + countD);
            System.out.println("F: " + countF);
            
        } else {
            
            System.out.println("No grades entered.");
            
        }
        
    }

    
    public void frequencyCounter(int grade) {

        switch (grade / 10) {
            case 10:
                
            case 9:
                countA++;
                break;
                
            case 8:
                countB++;
                break;
                
            case 7:
                countC++;
                break;
                
            case 6:
                countD++;
                break;
                
            default:
                countF++;
                break;
                
        }
        
    }

    
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Course Name: ");
        String name = input.nextLine();

        GradeBook gb = new GradeBook(name);
        gb.processGrades();
        
    }
    
}
