package crud2.db;

import crud2.exception.FileUnknownException;
import crud2.exception.RuntimeUnknownException;
import crud2.product.Product;

import java.io.*;
import java.util.Arrays;
import java.util.HashMap;

public class Productdb {

    private static HashMap<Integer, Product> map = new HashMap<>();


    public static HashMap<Integer, Product> getProduct() {
        return map;
    }

    static
    {

        try
        {

                try (FileReader fr = new FileReader("src/crud2/Product.txt");
                     BufferedReader br = new BufferedReader(fr);) {
                     String line;
                    while((line=br.readLine())!=null)
                    {
                        String[] data = line.split(",");
                        int id = Integer.parseInt(data[0]);
                        String name = data[1];
                        String description = data[2];
                        double price = Double.parseDouble(data[3]);
                        double quantity = Double.parseDouble(data[4]);


                        map.put(id, (new Product(id,name,description,price,quantity)));

                    }
                }
            }

        catch (FileNotFoundException e)
        {
            throw  new FileUnknownException("File not found");
        }
        catch (IOException e)
        {
            throw new RuntimeUnknownException("Runtime Exception");
        }
    }



}
