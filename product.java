public class Product {

    private int id;
    private String name;
    private double price;
    private int stock;
   
    public Product( int id, String name, double price, int stock){
        this.id=id;
        this.name=name;
        this.price=price;
        this.stock=stock;
    }

    int getId(){
        return id;
    }
    String getName(){
        return name;
    }
    int getStock(){
        return stock;
    }
    double getPrice(){
        return price;
    }
    public void dispaly(){
        System.out.println(id+" "+name+" RS :"+price+" "+stock);
    }
    
}

