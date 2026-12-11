import java.util.Scanner;

public class acuin{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int passed = 0;
        int failed = 0;

        int gradesAmnt = input.nextInt(); input.nextLine();
        int[] grades = new int[gradesAmnt];

        for (int grader = 0; grader < gradesAmnt; grader++){
            grades[grader] = input.nextInt();
            if (grades[grader] >= 75) {
                passed++;
            } else {
                failed++;
            }
        }
            System.out.printf("Results:%nPass: %d%nFail: %d%n", passed, failed);       
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
}