package revision4;
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class test3
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the age : ");
        int age = sc.nextInt();
        try
        {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rbu","root",""); //password in last
            Statement st = con.createStatement();
            String str = "select * from which age>" + age ;
            ResultSet rs  = st.executeQuery(str);
            while(rs.next())
            {
                System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getInt(3));
            }
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }
}

