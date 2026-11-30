package crud2;

import crud2.product.Product;
import crud2.service.ServiceImp;

import java.util.Scanner;

public class Main {

    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {


        int choice = 1;
        while(true) {

            System.out.println("1.Get By Id");
            System.out.println("2.Display");
            System.out.println("3.Add ");
            System.out.println("4.Update ");
            System.out.println("5.Delete ");
            System.out.println("6.Exit ");
            choice= sc.nextInt();
            try {


            switch (choice)
            {
                case 1:
                    forId();
                    break;

                case 2:
                    forDisplay();
                   break;

                case 3:
                    forAdd();
                    break;

               case 4:
                   forUpdate();
                    break;

                case 5:
                    forDelete();
                    break;

                case 6:
                    System.exit(0);
                default:
                    System.out.println("Invalid option");
            }}catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

    }

    static void  forId()
    {
        ServiceImp si=new ServiceImp();
        System.out.println("Enter Id to be searched");
        int n=sc.nextInt();

        System.out.println(si.SgetById(n));

    }


    static void  forDisplay()
    {
        ServiceImp si=new ServiceImp();
        System.out.println("All Products");

        for(Product p:si.SgetDisplay()){
        System.out.println(p);}

    }
    static void forAdd()
    {

        ServiceImp si=new ServiceImp();
        System.out.println("Enter new id");
        int i= sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the name");
        String n=sc.nextLine();
        System.out.println("Enter the Description");
        String d= sc.nextLine();
        System.out.println("Enter price");
        int p=sc.nextInt();
        System.out.println("Enter Quantity");
        int q=sc.nextInt();

        System.out.println(si.SgetAdd(i,n,d,p,q));
    }

    static void forUpdate()
    {

        ServiceImp si=new ServiceImp();
        System.out.println("Enter new id");
        int i= sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the name");
        String n=sc.nextLine();
        System.out.println("Enter the Description");
        String d= sc.nextLine();
        System.out.println("Enter price");
        int p=sc.nextInt();
        System.out.println("Enter Quantity");
        int q=sc.nextInt();

        System.out.println(si.SgetUpdate(i,n,d,p,q));
    }

    static void forDelete()
    {
        ServiceImp si=new ServiceImp();
        System.out.println("Enter id to be deleted");
        int id=sc.nextInt();

        System.out.println(si.SgetDelete(id));
    }


}
