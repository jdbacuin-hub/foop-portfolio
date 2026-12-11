import java.util.Scanner;

public class acuin{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int[] numberslist = new int[5];
        
        for (int lister = 0; lister < 5; lister++){
            numberslist[lister] = input.nextInt();
    }
        System.out.printf("Your favorite numbers are:%n");
        for (int lister = 0; lister < 5; lister++){
            System.out.printf("Number %d: %d%n", lister+1, numberslist[lister]);
        }
    }
}