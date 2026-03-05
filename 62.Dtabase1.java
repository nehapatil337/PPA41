import java.sql.*;       //step 1

class Database
{
    public static void main(String ar[]) throws Exception
    {

        Connection cobj = DriverManager.getConnection("jdbc:mysql://localhost:3306/pp41","root","root");   //step 2
        //////////////////////////////

        Statement sobj = cobj.createStatement();         //step 3

        ResultSet robj = sobj.executeQuery("select * from student");      //step 4

        while(robj.next())            //step 5
        {
            System.out.println("RID : "+robj.getInt("RID"));
            System.out.println("Name : "+robj.getString("Name"));
            System.out.println("City : "+robj.getString("City"));
            System.out.println("Marks : "+robj.getInt("Marks"));
        }

    }
}


//execute()           Create table
//executeQuery()      select
//executeUpdate()     delete / update / alter / insert