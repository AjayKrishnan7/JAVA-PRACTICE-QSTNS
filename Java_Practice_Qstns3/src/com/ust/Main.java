package com.ust;

import java.util.Scanner;

public class Main {
    static ProductDB db;  // Because we are using object p outside main function
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        db = new ProductDB();
        db.prd();





        int choice=0;
       while(true) {

           System.out.println("1.Get By Id");
           System.out.println("2.Display");
           System.out.println("3.Add ");
           System.out.println("4.Update ");
           System.out.println("5.Delete ");
           System.out.println("6.Exit ");
           choice= sc.nextInt();


           switch (choice) {
               case 1:
                   getbyId();
                   break;

               case 2:
                   getDisplay();
                   break;

               case 3:
                   getAdd();
                   break;
                case 4:
                    getUpdate();
                    break;
            case 5:
                getDelete();
                break;
               case 6:
                   System.exit(0);
               default:
                   System.out.println("Invalid input");
           }
       }
    }

    static void getbyId()
    {
        System.out.println("Enter id");
        int id= sc.nextInt();
        if(!db.map.containsKey(id))
        {
            System.out.println("No id found");
        }
        else
        {
            System.out.println(db.map.get(id));
        }

//Product pr =new Product();pr.setId(sc.nextInt())
    }
    static void getDisplay()
    {
        for(int key: db.map.keySet())
        {
            System.out.println(db.map.get(key));
        }
    }

    static void getAdd()
    {

        System.out.println("Enter New Id");
        int i=sc.nextInt();
        if(db.map.containsKey(i))
        {
            System.out.println("Id Already Present");
        }

        else
        {
        sc.nextLine();
        System.out.println("Enter the Name");
        String n=sc.nextLine();

        System.out.println("Enter the Description");
        String d=sc.nextLine();
        System.out.println("Enter the Price");
        int p=sc.nextInt();
        System.out.println("Enter the quantity");
        int q=sc.nextInt();

        db.map.put(i,new Product(i,n,d,p,q));

        }
    }

    static void getUpdate()
    {

        System.out.println("Enter Existing Id");
        int i=sc.nextInt();
        if(!db.map.containsKey(i))
        {
            System.out.println("No Id present");
        }
        else {
            sc.nextLine();
            System.out.println("Enter the Name");
            String n = sc.nextLine();

            System.out.println("Enter the Description");
            String d = sc.nextLine();
            System.out.println("Enter the Price");
            int p = sc.nextInt();
            System.out.println("Enter the quantity");
            int q = sc.nextInt();

            db.map.put(i,new Product(i,n,d,p,q));

        }
    }

    static void getDelete()
    {
        System.out.println("Enter Id to be Deleted");
        int i=sc.nextInt();
        if(!db.map.containsKey(i))
        {
            System.out.println("No id found to delete");
        }
        else
        {
            db.map.remove(i);
        }
    }

}


