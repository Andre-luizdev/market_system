package entities;

import java.util.ArrayList;
import java.util.List;

public class Inventory {

    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product){
        if(product != null){
            this.products.add(product);
            System.out.println("Succes: " + product.getName() + " added to the stock.");
        }else {
            System.out.println("Error: Attempt to add a null product.");
        }
    }

    public void removeProduct(Product product){
        if( product != null){
            this.products.remove(product);
            System.out.println("Succes: " + product.getName() + " remove from the stock.");
        }else {
            System.out.println("Error: Attempt to remove a null product.");
        }
    }

    public Product findPoductId(int id){
        for (Product e : products){
            if(e.getId()){
                return e;
            }
        }
        return null;
    }

    public Product findProductName(String name){
        for(Product p : products){
            if (p.getName().equalsIgnoreCase(name)){
                return p;
            }

        }
        return null;
    }

    public void showInventory(){
        System.out.println(" ----- List products ----- ");
        for(Product p : products){
            System.out.println(p);
        }
    }
}
