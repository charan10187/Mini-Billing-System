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
        final int MAX_ITEMS = 10;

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

                    if (f1 == -1) {
                        System.out.println("Invalid product");
                    } else {
                        System.out.println("Enter the quantity");
                        int quantity = sc.nextInt();

                        if (quantity < 1) {
                            System.out.println("Entered Quantity is wrong");
                        } else if (quantity > catalog[f1].getStock()) {
                            System.out.println("Out of stock");
                        } else {
                            int room = MAX_ITEMS - basket; // space left before adding

                            if (room == 0) {
                                System.out.println("Cart is Full");
                            } else if (quantity > room) {
                                System.out.println("Only " + room + " more unit allowed (" + basket + "/" + MAX_ITEMS
                                        + " in Cart)");
                            } else {
                                cartItems[cartCount] = catalog[f1].getName();
                                cartQuantity[cartCount] = quantity;
                                cartPrices[cartCount] = catalog[f1].getPrice();
                                cartCount++;
                                basket += quantity; // changes only when accepted
                                catalog[f1].reduceStock(quantity);

                                System.out.println(">> Added " + quantity + " X " + catalog[f1].getName());
                                System.out.println("Items added : " + basket + "/" + MAX_ITEMS);
                            }
                        }
                    }

                    System.out.println();
                    break;
                }

                case 3: {

                    System.out.println(">>> TOTAL BILL ");
                    if (cartCount > 0) {
                        double cost = 0;
                        for (int i = 0; i < cartCount; i++) {
                            System.out.println(cartItems[i] + " Rs " + cartPrices[i] + " X " +
                                    cartQuantity[i] + " = Rs " + cartQuantity[i] * cartPrices[i]);

                            cost += cartPrices[i] * cartQuantity[i];
                        }
                        System.out.println();
                        System.out.println("         Total Bill is : " + cost);
                        if (basket < MAX_ITEMS) {
                            System.out.println("Have you forgot Anything want to add something");
                            System.out.println();
                        }
                    } else {
                        System.out.println("No Items has added to cart add something to cart");
                    }
                    System.out.println();
                    break;
                }
                case 4: {
                    if (cartCount <= 0) {
                        System.out.println("Nothing to Checkout");
                    } else {
                        double cost = 0;
                        for (int i = 0; i < cartCount; i++) {
                            System.out.println(cartItems[i] + " Rs " + cartPrices[i] + " X " +
                                    cartQuantity[i] + " = Rs " + cartQuantity[i] * cartPrices[i]);
                            cost += cartQuantity[i] * cartPrices[i];
                        }
                        System.out.println("         Total Bill is : " + cost);
                        System.out.println(" Billing Successfull ");
                        System.out.println("      Thank You      ");
                        cartCount = 0;
                        basket = 0;
                    }
                    System.out.println();
                    break;
                }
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
