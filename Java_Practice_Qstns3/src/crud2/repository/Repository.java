package crud2.repository;

import crud2.product.Product;

import java.util.ArrayList;

public interface Repository {

    Product getById( int id);
    ArrayList<Product> getDisplay();
    String getAdd(int id,String name,String description,double price,double quantity);
    String getUpdate(int id,String name,String description,double price,double quantity);
    String getDelete(int id);



}
