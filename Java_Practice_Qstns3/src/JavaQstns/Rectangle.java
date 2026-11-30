package JavaQstns;

public class Rectangle
{
    private double length;
    private double width;

    Rectangle(double length, double width) {
        if(length>0 && width>0)
        {
            this.width = width;
            this.length = length;
        }
        else
        {
            System.out.println("error");
        }
    }

    public double getArea()
    {
        return length*width;

    }
    public double getPerimeter()
    {
        return 2*(length+width);

    }
    public boolean isSquare()
    {
        if(length==width)
        {
            return true;
        }
        return false;
    }

//    @Override
//    public String toString() {
//        return "JavaQstns.Rectangle{" +
//                "length= " + length +
//                ", width= " + width +
//                ", Area =" + getArea()+
//                ", Perimeter =" + getPerimeter()+
//                ", Is Square =" + isSquare()+
//                '}';
//    }


    public static void main(String[] args)
    {
        Rectangle r=new Rectangle(10,5);
        Rectangle r1=new Rectangle(7,7);

//        double a= r.getArea();
//        double p= r.getPerimeter();
//        boolean s= r.isSquare();
//
//        double a1= r1.getArea();
//        double p1= r1.getPerimeter();
//        boolean s1= r1.isSquare();



//        System.out.print("length:"+r.length);
//        System.out.print(" width:"+r.width);
//        System.out.print(" Area:"+a);
//        System.out.print(" Perimeter:"+p);
//        System.out.print(" Is Square:"+s);

        System.out.println(r);
        System.out.println(r1);


    }
}


