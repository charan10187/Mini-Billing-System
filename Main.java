public class Main{
    public static void main(String[] args){
        
        Product p = new Product(1,"MILK",38.0,4);

        System.out.println(p.getId());
        System.out.println(p.getName());
        System.out.println(p.getStock());
        System.out.println(p.getPrice());
        p.dispaly();

 
        }
    }