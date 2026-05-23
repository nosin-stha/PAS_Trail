package Controller;

import DAO.OtpDAO;
import DAO.UsersDAO;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;
import model.AdopterData;
import model.SessionData;

import utils.EmailService;
import utils.OTPGenerator;
import view.OTPWindow;
import view.ProviderExtraWindow;

public class OTPController {

    private final OTPWindow otpView;

    private final OtpDAO otpDAO = new OtpDAO();

    private final UsersDAO usersDAO = new UsersDAO();

    // =====================================================
    // OTP WINDOW CONTROLLER
    // =====================================================

    public OTPController(OTPWindow otpView) {

        this.otpView = otpView;

        otpView.addSendOtpListener(
                new SendOtpListener());

        otpView.addVerifyOtpListener(
                new VerifyOtpListener());
    }

    // =====================================================
    // OPEN WINDOW
    // =====================================================

    public void open() {

        otpView.setVisible(true);
    }

    // =====================================================
    // SEND OTP LISTENER
    // =====================================================

    class SendOtpListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            String email =
                    otpView.getTxtEmail()
                            .getText().trim();

            // =====================================
            // GENERATE OTP
            // =====================================

            String otp =
                    OTPGenerator.generateOTP();

            // =====================================
            // SAVE OTP
            // =====================================

            boolean saved =
                    otpDAO.saveOtp(email, otp);

            if (!saved) {

                JOptionPane.showMessageDialog(
                        otpView,
                        "Failed to save OTP!"
                );

                return;
            }

            // =====================================
            // SEND EMAIL
            // =====================================

            EmailService.sendOTP(email, otp);

            JOptionPane.showMessageDialog(
                    otpView,
                    "OTP Sent Successfully!"
            );
        }
    }

    // =====================================================
    // VERIFY OTP LISTENER
    // =====================================================

    class VerifyOtpListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            String email =
                    otpView.getTxtEmail()
                            .getText().trim();

            String otp =
                    otpView.getTxtOtp()
                            .getText().trim();

            // =====================================
            // VERIFY OTP
            // =====================================

            boolean verified =
                    otpDAO.verifyOtp(email, otp);

            if (!verified) {

                JOptionPane.showMessageDialog(
                        otpView,
                        "Invalid OTP!"
                );

                return;
            }

            // =====================================
            // ADOPTER
            // =====================================

            if (SessionData.role.equals("Adopter")) {

                AdopterData adopter =
                        new AdopterData();

                adopter.setUsername(
                        SessionData.username);

                adopter.setPassword(
                        SessionData.password);

                adopter.setEmail(
                        SessionData.email);

                boolean inserted =
                        usersDAO.insertAdopter(adopter);

                if (inserted) {

                    otpDAO.deleteOtp(email);

                    JOptionPane.showMessageDialog(
                            otpView,
                            "Adopter Registered Successfully!"
                    );

                    otpView.dispose();

                } else {

                    JOptionPane.showMessageDialog(
                            otpView,
                            "Registration Failed!"
                    );
                }
            }

            // =====================================
            // PROVIDER
            // =====================================

            else if (SessionData.role.equals("Provider")) {

                ProviderExtraWindow provider =
                        new ProviderExtraWindow();

                new SignUpController(provider).open();

                otpView.dispose();
            }
        }
    }
}