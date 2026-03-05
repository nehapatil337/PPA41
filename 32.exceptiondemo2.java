import java.util.*;
class exceptiondemo2
{
    public static void main(String arg[])
    {
        Scanner sobj = new Scanner(System.in);
        int Arr[] = {10,20,30,40,50};

        System.out.println("Enter the index of array");
        int i = sobj.nextInt();

        System.out.println("Data at the specified index is : "+Arr[i]);


    }

}
