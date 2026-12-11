import java.util.Scanner;

public class acuin{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        
        int ShirtNumb = sc.nextInt();
        sc.nextLine();
        String Name = sc.nextLine();
        char size = sc.next().charAt(0);
        double paid = sc.nextDouble();
        
        int packshirt = ShirtNumb / 5;
        int leftovershirt = ShirtNumb % 5;
        double  totalcost =(double) ShirtNumb * 285;
        double balance =  (double) totalcost - paid;
        int percentpaid = (int) ((paid / totalcost) * 100);
        boolean fullyPaid = paid >= totalcost;
        double paids = (double) paid;
        
        System.out.printf("Buyer: %s%n", Name);
        System.out.printf("Size: %s%n", size);
        System.out.printf("Shirts: %d%n", ShirtNumb);
        System.out.printf("Packs of 5: %d%n", packshirt);
        System.out.printf("Loose Shirts: %d%n", leftovershirt);
        System.out.printf("Total Cost: P%.2f%n", totalcost);
        System.out.printf("Amount Paid: P%.2f%n", paids);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.printf("Percent Paid: %d%n", percentpaid);
        System.out.printf("Fully Paid: %s", fullyPaid);
    }
    
    
    
    
    
}