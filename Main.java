package Mini_Billing_System;
import java.util.Scanner;
public class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String[] menu = {"1. View products","2. Add item to bill","3. View bill","4. Checkout","5. Exit"};
        System.out.println("Enter Choice");
        int user = sc.nextInt();
        
        switch (user) {
            case 1:
                String[] products = {"product 1","product 2","product 3","product 4","product 5","product 6","product 7","product 8"};

                break;
            case 2:
                
                break;
            case 3:
                
                break;
            case 4:
                
                break;
            case 5:
            
                break;
        
            default:
                break;
        }
    }
}