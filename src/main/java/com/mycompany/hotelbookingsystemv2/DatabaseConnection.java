/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hotelbookingsystemv2;
import java.sql.*;

/**
 *
 * @author Kavindu
 */
public class DatabaseConnection {
    public void connectToDatabase() {
      try {
         Class.forName("com.mysql.jdbc.Driver"); // Load the JDBC driver
         // ... rest of your connection logic using DriverManager ...
      } catch (ClassNotFoundException e) {
         // Handle the exception if the driver class is not found
         e.printStackTrace();
      }
   }
   
   public static void main(String[]args){
       Login login = new Login();
       login.setVisible(true);
       
}
   
   Connection con;
   public Statement stat;
   
   public DatabaseConnection() {
      System.out.println("Connected to database!");
      try {
         con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel_db", "root",
               "");
         stat = con.createStatement();

      } catch (SQLException e) {
         e.printStackTrace();
      }
   }
}


