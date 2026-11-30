package crud2.service;

import crud2.product.Product;
import crud2.repository.RepositoryImp;

import java.util.ArrayList;

public class ServiceImp implements Service{

    RepositoryImp ri=new RepositoryImp();
    @Override
    public Product SgetById(int id) {

        return ri.getById(id);
    }

    @Override
    public ArrayList<Product> SgetDisplay() {
        return ri.getDisplay();
    }

    @Override
    public String SgetAdd(int id,String name,String description,double price,double quantity) {
        return ri.getAdd(id,name,description,price,quantity);
    }

    @Override
    public String SgetUpdate(int id,String name,String description,double price,double quantity) {

        return ri.getUpdate(id,name,description,price,quantity);

    }

    @Override
    public String SgetDelete(int id) {
        return ri.getDelete(id);

    }
}
