package Controller;

import DAO.UsersDAO;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;
import model.SessionData;
import view.OTPWindow;
import view.ProviderExtraWindow;
import view.SignupWindow;

public class SignUpController {

    private SignupWindow signupView;

    private ProviderExtraWindow providerView;

    private final UsersDAO usersDAO = new UsersDAO();

    // =====================================================
    // SIGNUP WINDOW CONTROLLER
    // =====================================================

    public SignUpController(SignupWindow signupView) {

        this.signupView = signupView;

        signupView.addSignupListener(new SignupListener());
    }

    // =====================================================
    // PROVIDER WINDOW CONTROLLER
    // =====================================================

    public SignUpController(ProviderExtraWindow providerView) {

        this.providerView = providerView;

        providerView.addSaveProviderListener(
                new SaveProviderListener());
    }

    // =====================================================
    // OPEN WINDOW
    // =====================================================

    public void open() {

        if (signupView != null) {

            signupView.setVisible(true);

        } else if (providerView != null) {

            providerView.setVisible(true);
        }
    }

    // =====================================================
    // SIGNUP LISTENER
    // =====================================================

    class SignupListener implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {

        try {
            System.out.println("SIGNUP CLICKED");

            String username = signupView.getTxtUsername().getText().trim();
            String password = new String(signupView.getTxtPassword().getPassword()).trim();
            String confirmPassword = new String(signupView.getTxtConfirmPassword().getPassword()).trim();
            String email = signupView.getTxtEmail().getText().trim();
            String role = signupView.getCmbRole().getSelectedItem().toString();

            if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(signupView, "Fill all fields!");
                return;
            }

            if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(signupView, "Password mismatch!");
                return;
            }
            
            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                JOptionPane.showMessageDialog(signupView, "Invalid email format!");
                return;
            }
        
        
            UsersDAO dao = new UsersDAO();
            
            // check username exists
            if (dao.isUsernameExist(username)) {
                JOptionPane.showMessageDialog(signupView,"Username already exists!");
                return;
            }
        
            // check email exists
            if (dao.isEmailExist(email)) {
                JOptionPane.showMessageDialog(signupView, "Email already exists!");
                return;
            }

            SessionData.username = username;
            SessionData.password = password;
            SessionData.email = email;
            SessionData.role = role;

            OTPWindow otp = new OTPWindow();
            new OTPController(otp).open();

            signupView.dispose();

        } catch (Exception ex) {
                JOptionPane.showMessageDialog(signupView, "Error: " + ex.getMessage());
            }
        }
    }

    // =====================================================
    // SAVE PROVIDER LISTENER
    // =====================================================

    class SaveProviderListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            model.ProviderData provider =
                    new model.ProviderData();

            provider.setShelterName(
                    providerView.getTxtShelterName()
                            .getText().trim());

            provider.setLicenseID(
                    providerView.getTxtLicenseID()
                            .getText().trim());

            provider.setPhoneNumber(
                    providerView.getTxtPhoneNumber()
                            .getText().trim());

            provider.setAddress(
                    providerView.getTxtAddress()
                            .getText().trim());

            provider.setMissionStatement(
                    providerView.getTxtMissionStatement()
                            .getText().trim());

            provider.setAdoptionPolicy(
                    providerView.getTxtAdoptionPolicy()
                            .getText().trim());

            provider.setStartWorkDay(
                    providerView.getCmbStartDay()
                            .getSelectedItem().toString());

            provider.setEndWorkDay(
                    providerView.getCmbEndDay()
                            .getSelectedItem().toString());

            provider.setStartWorkHour(
                    providerView.getCmbStartHour()
                            .getSelectedItem().toString());

            provider.setEndWorkHour(
                    providerView.getCmbEndHour()
                            .getSelectedItem().toString());

            provider.setUsername(
                    SessionData.username);

            provider.setPassword(
                    SessionData.password);

            provider.setEmail(
                    SessionData.email);

            // =====================================
            // VALIDATION
            // =====================================

            if (provider.getShelterName().isEmpty()
                    || provider.getLicenseID().isEmpty()
                    || provider.getPhoneNumber().isEmpty()
                    || provider.getAddress().isEmpty()) {

                JOptionPane.showMessageDialog(
                        providerView,
                        "Please fill all required fields!"
                );

                return;
            }

            boolean inserted =
                    usersDAO.insertProvider(provider);

            if (inserted) {

                JOptionPane.showMessageDialog(
                        providerView,
                        "Provider Registered Successfully!"
                );

                providerView.dispose();

            } else {

                JOptionPane.showMessageDialog(
                        providerView,
                        "Provider Registration Failed!"
                );
            }
        }
    }
}