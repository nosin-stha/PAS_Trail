/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pet_adopion_system;
import Controller.SignUpController;
import view.SignupWindow;

/**
 *
 * @author Dell
 */
public class Pet_Adopion_System {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        SignupWindow view = new SignupWindow();
        SignUpController controller = new SignUpController(view);

        controller.open();
    }
}
