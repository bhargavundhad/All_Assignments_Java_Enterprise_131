package servlets;


import java.sql.Connection;
import javax.naming.Context;        
import javax.naming.InitialContext;
import javax.sql.DataSource;

public class DBConnection {

    public static Connection getConnection() throws Exception {
            Context initContext = new InitialContext();
            
            DataSource ds = (DataSource) initContext.lookup("jdbc/fStore");
            
            return ds.getConnection();
    }
}