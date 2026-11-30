package JavaQstns;

import java.util.Scanner;

public class StudentReport
{
    private String name;
    private int rollNo;
    private int[] marks;

     StudentReport(String name, int rollNo)
    {
        this.name=name;
        this.rollNo=rollNo;
        this.marks=new int[5];
    }


    void SetMark(int SubjectIndex, int mark)
    {
        if (mark >= 0 && mark <= 100 && (SubjectIndex>=0 && SubjectIndex<marks.length))
        {
            marks[SubjectIndex] = mark;

        }
        else
        {
            System.out.println("Invalid");
        }
    }
        int getTotal()
        {
            int s=0;
            for(int i=0;i<marks.length;i++)
            {
                s=s+marks[i];
            }
            return s;
        }

        double getAverage()
        {
            double avg=0;
            avg=getTotal()/(double)marks.length;

            return avg;
        }

        char getGrade()
        {
            double tempavg=getAverage();

                if(tempavg>=90)
                {
                    return 'A';
                }

                else if(tempavg>=75)
                {
                    return 'B';
                }
                else if(tempavg>=60)
                {
                    return 'C';
                }
                else if(tempavg>=40)
                {
                    return 'D';
                }
                else
                {
                    return 'F';
                }

            }

        public void report()
        {
            for(int i=0;i<marks.length;i++)
            {
                System.out.println("Subject"+i+":"+marks[i]);
            }
        }

        void display()
        {
            System.out.print("Name:"+name);
            System.out.print(" Total:"+getTotal());
            System.out.print(" Average:"+getAverage());
            System.out.print(" Grade:"+getGrade());
            System.out.println();
            System.out.println("----REPORT CARD----");
            report();

        }




    public static void main(String[] args)
    {
        StudentReport s=new StudentReport("Ajay",1);
        int[] marks= new int[5];
        int m=0;
        Scanner sc= new Scanner(System.in);
        for(int i=0;i<5;i++)
        {
            s.SetMark(i,sc.nextInt());
        }
    s.display();
    }

}