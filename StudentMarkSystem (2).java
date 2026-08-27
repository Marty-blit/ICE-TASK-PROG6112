import java.util.Scanner;

public class StudentMarkSystem {

    static Scanner input = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        System.out.print("Enter number of students: ");
        int students = input.nextInt();
        
        System.out.print("Enter number of subjects: ");
        int subjects = input.nextInt();
        
        int marks[][] = new int[students][subjects];

        getMarks(marks, students, subjects);
        
        System.out.println();
        System.out.println("Student Scores");
        
        printMarks(marks);
        
    }
    
    public static void getMarks(int marks[][], int s, int sub) {
        for(int i = 0; i < s; i++) {
            System.out.println("Enter scores for Student " + (i+1));
            
            for(int j = 0; j < sub; j++) {
                System.out.print("Subject " + (j+1) + ": ");
                marks[i][j] = input.nextInt();
            }
            System.out.println(); 
        }
    }
    
    public static void printMarks(int marks[][]) {
        int count = 1;
        for(int[] studentMarks : marks) {
            System.out.print("Student " + count + ": ");
            
            for(int m : studentMarks) {
                System.out.print(m + " ");
            }
            System.out.println();
            count++;
        }
    }
}