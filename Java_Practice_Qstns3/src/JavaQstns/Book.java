package JavaQstns;

public class Book {

    private String title;
    private String author;
    private double price;
    private boolean isAvailable;

    Book(String title,String author,double price)
    {
        this.title=title;
        this.author=author;
        this.price=price;
        this.isAvailable=true;
    }

    void borrow()
    {
        if(isAvailable)
        {
            this.isAvailable=false;
            System.out.print(" Borrowed: "+title);

        }
        else
        {
            System.out.print(" Error: Already borrowed! ");
        }
    }

    void returnBook()
    {
        if(!isAvailable)
        {
            this.isAvailable=true;
            System.out.print(" Returned :"+title);
        }
    }

    void displayInfo()
    {
        System.out.print(" Title:"+title);
        System.out.print(" Author:"+author);
        System.out.print(" Price:"+price);
        if(isAvailable)
        {
            System.out.println(" Returned ");
        }
        else
        {
            System.out.println(" Not Returned ");
        }

    }

    public static void main(String[] args) {

        Book[] b={new Book(" Clean Code","Ali",499),
                  new Book(" Average Code","Jam",499),
                   new Book(" Worst code","Ajay",499)};

        for(int i=0;i<b.length;i++)
        {
            b[i].displayInfo();
        }
        System.out.println(" ");
        b[0].borrow();
        b[0].borrow();
        b[0].returnBook();
        b[0].borrow();

    }


}
