 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.Connection;
import model.UserData;
import pet_adopion_system.MySqlConnector;
import java.sql.PreparedStatement;

/**
 *
 * @author Dell
 */
public class UserDao {
    MySqlConnector mysql = new MySqlConnector();
    
    public void createUser(UserData user){
        String sql = "insert into users(username, email, password) values(?,?,?)";
        Connection conn = mysql.openConnection();
        try (PreparedStatement pstm = conn.prepareStatement(sql)){
            pstm.setString(1, user.getUsername());
            pstm.setString(2, user.getEmail());
            pstm.setString(3, user.getPassword());
            pstm.executeUpdate();
            
        }catch(Exception e){
            System.out.println(e);
        }finally{
            mysql.closeConnection(conn);
        }
    }
}
