import java.io.*;

class Wrapper 
{
    public static void main(String arg[])
    {
        int no = 11;

        Integer iobj = new Integer(no);        //Boxing-Converting primitive to wrapper

        System.out.println(no);
        System.out.println(iobj);

        int x = iobj;            //Unboxing-Cinverting wrapper to primitive
        System.out.println(x);


    }
}
