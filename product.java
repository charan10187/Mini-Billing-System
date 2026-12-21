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

    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getStock(){
        return stock;
    }
    public double getPrice(){
        return price;
    }
    public void display(){
        System.out.println(id+"   "+name+"   Rs "+price+"   Stock: "+stock);
    }
    public void reduceStock(int quantity){
        stock=stock-quantity;

    }
        
}

