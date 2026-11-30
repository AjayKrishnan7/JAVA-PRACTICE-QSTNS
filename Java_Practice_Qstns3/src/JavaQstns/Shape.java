package JavaQstns;

import javafx.scene.shape.TriangleMesh;

abstract class shape {
    String shapeName;

    abstract double area();

    abstract double perimeter();

    void displayinfo() {
        System.out.println(shapeName+" "+area() + " " +perimeter());

    }

    public static void main(String[] args) {

        circle c=new circle("circle",7);
        Rectanglee r=new Rectanglee(5,10);
        Trianglee t=new Trianglee(6,4,5,5,6);

        c.displayinfo();
        r.displayinfo();
        t.displayinfo();

//        System.out.println(c.displayinfo());
//        System.out.println(r.displayinfo());
//        System.out.println(t.displayinfo());
    }
}

        class circle extends shape {
            double r;
            circle(String shape,double r)
            {
                this.shapeName="Circle";
                this.r=r;
            }


            @Override
            double area() {
                return Math.PI*r*r;
            }

            @Override
            double perimeter() {
                    return 2 * Math.PI * r;
            }
        }


        class Rectanglee extends shape {

            double l;
            double w;

            Rectanglee(double l, double w)
            {
                this.l=l;
                this.w=w;
                this.shapeName="Rectangle";

            }
            @Override
            double area() {
                return l * w;
            }

            @Override
            double perimeter() {
                return 2 * (l + w);
            }
        }

        class Trianglee extends shape {
            double b;
            double h;
            double s1;
            double s2;
            double s3;

                Trianglee(double b, double h, double s1, double s2, double s3) {
                this.b=b;
                this.h=h;
                this.s1=s1;
                this.s2=s2;
                this.s3=s3;
                this.shapeName="Triangle";
            }

            @Override
            double area()
            {
                return  0.5*b*h;
            }

            @Override
            double perimeter()
            {
                return s1+s2+s3;
            }
        }
