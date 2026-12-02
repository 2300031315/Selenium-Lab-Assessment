package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Jdbconnection {

    public static void main(String[] args) {

        String host = "localhost";
        String port = "3306";

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://" + host + ":" + port + "/qadbt",
                    "root",
                    "Gopal@1234"
            );

            System.out.println("Database connected successfully!");

            Statement s = con.createStatement();

            ResultSet rs = s.executeQuery(
                    "SELECT * FROM gitcredentials WHERE name='gopal'"
            );

            while (rs.next()) {
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Username: " + rs.getString("username"));
                System.out.println("Password: " + rs.getString("password"));
            }

            rs.close();
            s.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}