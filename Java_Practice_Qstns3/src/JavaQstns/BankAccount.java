package JavaQstns;

public class BankAccount {
    private String acc;
    private String hld;
    private double bal;

     BankAccount(String acc,String hld,double bal)
    {
        this.acc=acc;
        this.hld=hld;
        this.bal=bal;
    }

    void deposit(double amount)
    {
        double dep=0;
        dep=amount;
        if(dep<=0)
        {
            System.out.print("Deposited:"+amount+" Invalid depsoit Amount");
        }
        else
        {
            bal = bal + amount;
            System.out.print(" Deposited:"+amount+" Balance"+bal);
        }
    }

    void withdraw(double amount)
    {
        double w=0;
        w=amount;
        if(w>bal)
        {
            System.out.print(" Witharawn:"+amount+" Insuff Balance!!!"+" Balance"+bal);
        }
        else if(w<=0)
        {
            System.out.print(" Withdrawn"+amount+ " Invalid Amount");
        }
        else
        {
            bal = bal - amount;
            System.out.print(" Withdrawn:"+amount+" Balance"+bal);
        }

    }
    void getBalance()
    {
        System.out.print(" Balance :"+bal);
    }
    void displayAccount()
    {
        System.out.print(" Account :"+acc);
        System.out.print(" Holder :"+hld);
        System.out.println(" Balance :"+bal);
    }

    public static void main(String[] args)
    {
        BankAccount ba=new BankAccount("ACC001","Ajay",5000);


        ba.displayAccount();
        ba.deposit(2000);
        ba.withdraw(3000);
        ba.withdraw(6000);



    }
}
