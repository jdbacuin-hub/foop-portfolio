import java.util.Scanner;

public class acuin{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        double WWgrader = 0.20;
        double PTgrader = 0.50;
        double examgrader = 0.30;
        double passing = 75;

        String Name = sc.nextLine();
        double WWgrades = sc.nextDouble();
        sc.nextLine();
        double PTgrades = sc.nextDouble();
        
        double gbexam = (WWgrades * 0.20) + (PTgrades * 0.50);
        double examscore = (75 - gbexam) / 0.30;
        double hpgrade = gbexam + (100 * 0.30);
        
        System.out.printf("Name: %s%n", Name);
        System.out.printf("Written Work: %.2f%n", WWgrades);
        System.out.printf("Performance Task: %.2f%n", PTgrades);
        System.out.printf("Grade Before Exam: %.2f%n", gbexam);
        System.out.printf("Exam Score Needed: %.2f%n", examscore);
        System.out.printf("Highest Possible Grade: %.2f%n", hpgrade);
        
        
        
        
        
        
        
        
        
    }
}