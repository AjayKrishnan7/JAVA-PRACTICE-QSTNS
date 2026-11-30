package JavaQstns;

public class Invoice implements Payable{

    String partNumber;
    String description;
    int quantity;
    double pricePerItem;

    Invoice(String partNumber,String description,int quantity,double pricePerItem)
    {
        this.partNumber=partNumber;
        this.description=description;
        this.pricePerItem=pricePerItem;
        this.quantity=quantity;
        this.pricePerItem=pricePerItem;
    }

    @Override
    public double getPaymentAmount()
    {
        return quantity * pricePerItem;
    }

    @Override
    public String toString() {
        return "Invoice " +
                 partNumber +" " +
                description + " " +
                " Rs."+getPaymentAmount();
    }
}