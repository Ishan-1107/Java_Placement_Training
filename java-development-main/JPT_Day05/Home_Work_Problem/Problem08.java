//Problem statement: Create Product with ID, name and price. Create ShoppingCart that stores Product objects in an ArrayList. Implement addProduct(), displayProducts() and calculateTotal(). Add at least three products
package JPT_Day05.Home_Work_Problem;

import java.util.ArrayList; class Product {    
    int id; String name; 
    double price;   
    Product(int id,String name,double price) {        
        this.id=id; this.name=name; this.price=price;    
    } 
} 

class ShoppingCart {   
     ArrayList<Product> products=new ArrayList<>();    
     void addProduct(Product p) { 
        products.add(p); 
    }    
    void displayProducts() {        
        for (Product p:products)           
             System.out.println(p.id+" "+p.name+" "+p.price);   
            }    
    double calculateTotal() {       
        double total=0;       
        for (Product p:products) total+=p.price;        
        return total;    
    } 
}

public class Problem08 {
      public static void main(String[] args) {        
        ShoppingCart cart=new ShoppingCart();
        cart.addProduct(new Product(1,"Laptop",50000));        
        cart.addProduct(new Product(2,"Mouse",500));        
        cart.addProduct(new Product(3,"Keyboard",1500));        
        cart.displayProducts();       
        System.out.println("Total: "+cart.calculateTotal());    
    }
}
