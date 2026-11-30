package crud2.repository;

import crud2.db.Productdb;
import crud2.exception.ProductFounndException;
import crud2.exception.ProductNotFounndException;
import crud2.product.Product;

import java.util.ArrayList;
import java.util.Scanner;



public class RepositoryImp implements Repository{


    @Override
    public Product getById(int id) {

        if(Productdb.getProduct().get(id)==null)
        {
           throw new ProductNotFounndException("Product not Found");
        }

        return Productdb.getProduct().get(id);
    }

    @Override
    public ArrayList<Product> getDisplay() {

        return new ArrayList<>(Productdb.getProduct().values());
    }

    @Override
    public String getAdd(int id,String name,String description,double price,double quantity) {

        if(Productdb.getProduct().containsKey(id))
        {
            throw new ProductFounndException("Product already Present");
        }
        else
        {
            Productdb.getProduct().put(id,new Product(id,name,description,price,quantity));
            return "Product is added";
        }
    }

    @Override
    public String getUpdate(int id,String name,String description,double price,double quantity)
    {

        if(!Productdb.getProduct().containsKey(id))
        {
            throw new ProductNotFounndException("Product not Present");
        }
        else
        {
            Productdb.getProduct().put(id,new Product(id,name,description,price,quantity));
            return "Product is added";
        }

    }

    @Override
    public String getDelete(int id) {

        if(!Productdb.getProduct().containsKey(id))
        {
            throw new ProductNotFounndException("Not Present");
        }
        else
        {
            Productdb.getProduct().remove(id);
        }
        return "Item Deleted";
    }

}
