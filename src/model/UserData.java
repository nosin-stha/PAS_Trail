/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Dell
 */
public class UserData {
    private int user_id;
    private String admin_username;
    private String username;
    private String password;
    private String email;
    
    
    public int getUserID(){
        return user_id;
    }
    public void setID(int user_id) {
        this.user_id = user_id;
    }
    
    
    
    public String getAdminUsername(){
        return admin_username;
    }
    public void setAdminUsername(String admin_username) {
        this.admin_username = admin_username;
    }
    
    
    
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    
    
    
    
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    
    
    
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    
    public UserData(String username, String email, String password){
        this.username = username;
        this.email = email;
        this.password= password;
    }
    
    public UserData(String admin_username, String password){
        this.admin_username = admin_username;
        this.password = password;
    }
}
