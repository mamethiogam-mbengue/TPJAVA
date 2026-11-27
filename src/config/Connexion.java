package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connexion {
    private static  String URL =" jdbc:mysgl://localhos:3306:/banque";
    private  static  String username ="myuser";
    private  static  String password = "mapassword";

    public  static Connection ouvrir()throws SQLException{
        return DriverManager.getConnection(URL,username,password);

    }


    }



