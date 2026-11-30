package JavaQstns;

public class Student {

    int studentid;
    String studentname;
    double tuitionfee;

    Student(int studentid,String studentname,double tuitionfee)
    {
        this.studentid=studentid;
        this.studentname=studentname;
        this.tuitionfee=tuitionfee;
    }

    public void setStudentid(int studentid)
    {
        this.studentid=studentid;
    }
    public void setStudentname(String studentname)
    {
        this.studentname=studentname;
    }
    public void setTuitionfee(double tuitionfee)
    {
        this.tuitionfee=tuitionfee;
    }

    public int getStudentid(int id)
    {
        return id;
    }
    public String getStudentname(String name)
    {
        return name;
    }

    public double getTuitionfee(double tuitionfee)
    {
        return tuitionfee;
    }

    public double calculateTotalFee()
    {
        double total=tuitionfee+(tuitionfee*0.05);
        return total;
    }

    public static void main(String[] args) {

        Student s=new Student(1,"ajay",2.3);
        Student s1=new Student(2,"abhi",3.5);

        double x= s.calculateTotalFee();
        double y= s1.calculateTotalFee();

        System.out.println("ID: "+s.studentid+" Name: "+s.studentname+" Total: "+x);
        System.out.println("ID: "+s1.studentid+" Name: "+s1.studentname+" Total: "+y);
    }
}

