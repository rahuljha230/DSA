package revision4;
import java.sql.* ;
import java.sql.DriverManager;
import java.sql.Connection;
import java.util.Scanner;

public class test2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter id , name and age : ");
        int id = sc.nextInt();
        String name = sc.next();
        int age = sc.nextInt();
        try
        {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rbu","root",""); //password in last
            Statement st = con.createStatement();
         // insert into student(id,name,age) values(200,'udit',40)
        String str = " insert into student(id,name,age) values("+id+",'"+name+",'"+age+")";
        st.executeUpdate(str);
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }
}



