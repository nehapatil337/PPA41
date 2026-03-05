class Multi
{
    public static void main(String arg[])
    { //Arr is 2-dimensional array which contains 3 one dimensional array
        //array,each one dimensinal array contains 4 elements
        //each element is of type integer

        //Allowed in C and C++
        //int Arr[3][4] = {{10,20,30,40},{50,60,70,80},{90,100,110,120}};

        int Arr[][] = {{10,20,30,40},{50,60,70,80},{90,100,110,120}};

        System.out.println(Arr.length);
        System.out.println(Arr[0].length);



    }
}