/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pet_adopion_system;
import java.sql.*;
/**
 *
 * @author Dell
 */


public interface Db {

   Connection openConnection();
   void closeConnection(Connection conn);
   ResultSet runQuery(Connection conn, String query);
   int excecuteUpdate(Connection conn, String query);
}
