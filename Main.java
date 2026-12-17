public class Main {
    public static void main(String[] args) {

        Product[] catalog = new Product[5];

        catalog[0] = new Product(1, "product 1", 10.00, 5);
        catalog[1] = new Product(2, "product 2", 20.00, 4);
        catalog[2] = new Product(3, "product 3", 30.00, 3);
        catalog[3] = new Product(4, "product 4", 40.00, 2);
        catalog[4] = new Product(5, "product 5", 50.00, 1);

        for (int i = 0; i < catalog.length; i++) {
            catalog[i].display();
        }

    }
}