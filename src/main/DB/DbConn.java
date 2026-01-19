package DB;

import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.*;
import java.util.Calendar;

public class DbConn {

    public static void main(String[] args) throws ClassNotFoundException, SQLException, InstantiationException, IllegalAccessException {

        // import the package
        // Load and register the driver (Optional)
        // create Connection
        // execute the statement
        // close the connection

        String url="jdbc:mysql://localhost:3306/parking?serverTimezone=America/Los_Angeles";
        String uname="root";
        String pass="kolkata@!1";
        String query ="select * from students ";

//        Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

        Connection con = DriverManager.getConnection(url,uname,pass);
//        Statement st= con.createStatement();
//        String sql="insert into students values(22,'Manav123')";
//        st.execute(sql);

//        String updsql="update students set sname='RavanNew' where sid=20";
//        st.execute(updsql);

//        String delsql="delete from students where sid=22";
//        st.execute(delsql);
//
//        ResultSet rs= st.executeQuery(query);
        // Fetch only one/first roe
//        rs.next();
//        System.out.println(rs.getString("sname")+" Connection Established");
        // fetch all result
//        while (rs.next())
//            System.out.println(rs.getInt("sid")+" - "+
//                    rs.getString("sname"));
        String sql="insert into students values(?,?)";

        PreparedStatement pst= con.prepareStatement(sql);
        pst.setInt(1,25);
        pst.setString(2,"Raman");

        pst.execute();

        con.close();

    }
}
