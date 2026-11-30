package JavaQstns;

abstract class Employee
{
    String name;
    int id;

    abstract double calSalary();

    Employee(String name,int id)
    {
        this.name=name;
        this.id=id;

    }

    public static void main(String[] args) {
        Employee[] n1= {new FullTimeEmployee("Ajay",1,60000),new PartTimeEmployee("Ali",2,250,80)};

        for(int i=0;i<n1.length;i++)
        {
            System.out.println(n1[i]);
        }
    }

}

class FullTimeEmployee extends Employee
{
    double salary;
    FullTimeEmployee(String name, int id, double salary)
    {
        super(name,id);
        this.salary=salary;
    }

    double calSalary()
    {

        return salary;
    }

    @Override
    public String toString() {
        return name +"(FT) Salary: "+calSalary()+ '\'';
    }
}

class PartTimeEmployee extends Employee
{
    int rate;
    int hours;
    PartTimeEmployee(String name, int id,int rate, int hours)
    {
        super(name,id);
        this.rate=rate;
        this.hours=hours;    }
    double calSalary()
    {
        int salpt=0;
        salpt = rate * hours;
        return salpt;
    }

    @Override
    public String toString() {
        return name+ "(PT)"+ '\'' + "Salary :" +calSalary()     ;
    }
}