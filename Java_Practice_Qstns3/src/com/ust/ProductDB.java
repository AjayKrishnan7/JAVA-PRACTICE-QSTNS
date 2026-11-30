package com.ust;

import java.util.HashMap;

public class ProductDB {
    static HashMap<Integer, Product> map ;
    static {

         map=new HashMap<>();
    }

        void prd()
        {
            map.put(1, new Product(1, "Athul", "abc", 2000, 3));
            map.put(2,new Product(2, "Jam", "bac", 4000, 4));
            map.put(3,new Product(3, "Ali", "cdc", 5000, 5));
        }

}
