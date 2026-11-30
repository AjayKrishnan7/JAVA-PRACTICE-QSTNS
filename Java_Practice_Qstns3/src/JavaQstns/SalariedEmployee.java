package JavaQstns;

public class SalariedEmployee implements Payable{

    String name ;
    double weeklySalary ;

    SalariedEmployee(String name, double weeklySalary)
    {
        this.name=name;
        this.weeklySalary=weeklySalary;
    }

    @Override
    public double getPaymentAmount()
    {
        return weeklySalary;
    }

    @Override
    public String toString() {
        return
                " Employee "+name+":" +"Rs " + weeklySalary;
    }
}
