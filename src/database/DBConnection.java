package database;

import java.io.FileInputStream;
import java.util.Properties;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private DBConnection() { }

    public static Connection getConnection() throws SQLException {

        Properties props =new Properties();
        try(FileInputStream fs=new FileInputStream("config.properties")){
            props.load(fs);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Connector/J is missing from the lib folder/classpath.", e);
        }
        return DriverManager.getConnection(props.getProperty("db.url"),props.getProperty("db.user"), props.getProperty("db.password"));
    }
}
