import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Product[] catalog = new Product[5];
        
        catalog[0] = new Product(1, "product 1", 10.00, 5);
        catalog[1] = new Product(2, "product 2", 20.00, 4);
        catalog[2] = new Product(3, "product 3", 30.00, 3);
        catalog[3] = new Product(4, "product 4", 40.00, 2);
        catalog[4] = new Product(5, "product 5", 50.00, 1);
        
        String[] cartItems = new String[10];
        int[] cartQuantity = new int[10];
        double[] cartPrices = new double[10];
        int cartCount = 0;
        int basket = 0;
        double cost = 0;

        int choice = 0;
        String[] menu = { "===== MINI BILLING SYSTEM =====", "1. View products ", "2. Add item to bill",
                "3. View bill", "4. Checkout", "5. Exit", "Enter choice:" };

        Scanner sc = new Scanner(System.in);

        while (choice != 5) {

            for (int i = 0; i < menu.length; i++) {

                System.out.println(menu[i]);
            }
            choice = sc.nextInt();
            System.out.println();

            switch (choice) {
                case 1: {

                    System.out.println("ID  Name        Price     Avl.Stock");
                    for (int i = 0; i < catalog.length; i++) {
                        catalog[i].display();
                    }
                    
                    System.out.println();
                    break;
                }
                
                case 2: {
                    // >>> Stage 4 started
                    System.out.println("ID  Name        Price     Avl.Stock");
                    for (int i = 0; i < catalog.length; i++) {
                        catalog[i].display();
                    }

                    System.out.println("Enter the Item ID : ");
                    int pi = sc.nextInt();
                    int f1 = -1;
                    for (int i = 0; i < catalog.length; i++) {

                        if (catalog[i].getId() == pi) {
                            f1 = i;
                            break;
                        }
                    }
                    if (f1 != -1) {
                        System.out.println("Enter the quantity");
                        int quantity = sc.nextInt();
                        
                        if (catalog[f1].getStock() >= quantity && quantity > 0) {
                            basket += quantity;
                            if (basket<10) {
                                cartItems[cartCount] = catalog[f1].getName();
                                cartQuantity[cartCount] = quantity;
                                cartPrices[cartCount] = catalog[f1].getPrice();
                                cartCount++;
                                
                                catalog[f1].reduceStock(quantity);
                                System.out.println(">> Added " + quantity + " X " + catalog[f1].getName());
                                System.out.println("Items added : " + basket + "/" + cartItems.length);
                                // System.out.println("if"+basket);
                            }else if (basket==10){
                                // System.out.println("elif"+basket);                                
                                catalog[f1].reduceStock(quantity);
                                System.out.println(">> Added " + quantity + " X " + catalog[f1].getName());
                                System.out.println("Cart is Full");
                            } 
                            else{
                                // System.out.println("else"+basket);
                                if(basket==10){
                                    System.out.println("Cart is Full");
                                }
                                
                                basket-=quantity;
                                System.out.println("only "+(basket-10)+" more unit allowed ("+basket+"/10 in Cart)");
                            }

                        } else if (quantity < 1) {
                            System.out.println("Entered Quantity is wrong");
                        } else {
                            System.out.println("Out of stock");
                        }

                    } else {
                        System.out.println("Invalid product");

                    }

                    System.out.println();
                    break;
                }
                case 3: {

                    System.out.println(">>> TOTAL BILL ");
                    if (cartCount >0) {

                        for (int i = 0; i < cartCount; i++) {
                            System.out.println(cartItems[i] + " Rs " + cartPrices[i] + " X " +
                                    cartQuantity[i] + " = Rs " + cartQuantity[i] * cartPrices[i]);

                            cost += cartPrices[i] * cartQuantity[i];
                        }
                        System.out.println();
                        System.out.println("         Total Bill is : " + cost);
                        if (basket<
                            10) {
                            System.out.println("Have you forgot Anything want to add something");
                            System.out.println();
                        }
                    } else {
                        System.out.println("No Iteam has added to cart add something to cart");
                    }
                    break;
                }
                case 4:
                    if(cartCount<=0){
                        System.out.println("Nothing to Check");                        
                    }
                    else{
                        System.out.println("         Total Bill is : " + cost);
                        System.out.println("Thank You");
                        cartCount=0;
                        basket=0;
                        cost=0;    
                    }
                    System.out.println();
                    break;
                case 5:
                    System.out.println(">> Visit Again ");
                    System.out.println();
                    break;
                default:
                    System.out.println(">> Invalid choice");
                    System.out.println();
                    break;
            }

        }

    }
}
