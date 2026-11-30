package crud2.service;

import crud2.product.Product;

import java.util.ArrayList;

public interface Service {

    Product SgetById(int id);
    ArrayList<Product> SgetDisplay();
    String SgetAdd(int id,String name,String description,double price,double quantity);
    String SgetUpdate(int id,String name,String description,double price,double quantity);
    String SgetDelete(int id);


}
