package jdbcconnection;
import java.sql.*;

public class Main {

	public static void main(String[] args) throws Exception
	{
		String url="jdbc:mysql://localhost:3306/sys";
		String user="root";
		String pass="root123";
		String query="select sname from student where rollno=2";
		Class.forName("com.mysql.jdbc.Driver");
		Connection con=DriverManager.getConnection(url, user, pass);
		Statement st=con.createStatement();
		
	    ResultSet rs=st.executeQuery(query);
	    rs.next();
	    String name=rs.getString("sname");
	    System.out.println(name);
	    st.close();
	    con.close();
		System.out.println("shilpa");

	}

}
