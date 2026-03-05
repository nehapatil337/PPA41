 import java.util.*;
 
class Book
{
    public String Name;
    public int price;

    public Book(String s, int i)
    {
        this.Name = s;
        this.price = i;
    }
 
    public void Display()
    {
        System.out.println("Book name :"+this.Name+" Price :"+this.price);
    }
}

class Collections3
{
    public static void main(String arg[])
    {
        LinkedList <Book>lobj = new LinkedList<Book>();

        lobj.add(new Book("Let us C",400));
        lobj.add(new Book("Data Structure",580));
        lobj.add(new Book("C++ Programming",980));
        lobj.add(new Book("Angular Web Development",790));

        Iterator iobj = lobj.iterator();
        Book bref = null;
        System.out.println("Elements of LinkedList are :");

        while(iobj.hasNext())
        {
            bref = (Book)iobj.next();
            bref.Display();
        }

        lobj.clear();

    }

  

}   