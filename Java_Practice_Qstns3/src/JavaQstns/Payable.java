package JavaQstns;

public interface Payable {

    double getPaymentAmount();

    public static void main(String[] args) {

        double s;

        Payable[] p={new Invoice("p001","(Notebook)",10,30),
                new SalariedEmployee("Meena",15000)};


        for(int i=0;i<p.length;i++){
            System.out.print(" "+p[i]+" ");
        }

        s=p[0].getPaymentAmount()+p[1].getPaymentAmount();

        System.out.println(" Total Payable "+s);
    }

}
