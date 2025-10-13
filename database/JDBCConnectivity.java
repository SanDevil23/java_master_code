package com.mycompany.mavenproject1.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCConnectivity {
    public static void main(String[] args) {
        Connection connection = null;
        try{
            Class.for("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/mydb", "mydbuser", "mydbuser"
            );

            Statement statement = connection.createStatement();

            ResultSet resultSet = statement.executeQuery("SELECT * FROM designation");

            while(resultSet.next()){
                int code = resultSet.getInt("code");
                String title  = resultSet.getString("title").trim();
                System.out.println("Code: " + code + " | Title: " + title);
            }

            // close resources

            resultSet.close();
            statement.close();
            connection.close();
        } catch (Exception e){
            System.out.println(e);
        }
    }
}
