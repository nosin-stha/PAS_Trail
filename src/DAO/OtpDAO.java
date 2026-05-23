package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import pet_adopion_system.MySqlConnector;

public class OtpDAO {

    private final MySqlConnector mysql = new MySqlConnector();

    // =========================================
    // SAVE OTP
    // =========================================
    public boolean saveOtp(String email, String otp) {

        Connection conn = null;

        String query = "REPLACE INTO otp(email, otp_code) VALUES(?, ?)";

        try {

            conn = mysql.openConnection();

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, otp);

            int rowsInserted = ps.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {

            System.out.println("Save OTP Error: " + e.getMessage());

        } finally {

            mysql.closeConnection(conn);
        }

        return false;
    }

    // =========================================
    // GET OTP
    // =========================================
    public String getOtp(String email) {

        Connection conn = null;

        String query = "SELECT otp_code FROM otp WHERE email = ?";

        try {

            conn = mysql.openConnection();

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getString("otp_code");
            }

        } catch (SQLException e) {

            System.out.println("Get OTP Error: " + e.getMessage());

        } finally {

            mysql.closeConnection(conn);
        }

        return null;
    }

    // =========================================
    // VERIFY OTP
    // =========================================
    public boolean verifyOtp(String email, String otp) {

        String savedOtp = getOtp(email);

        if (savedOtp == null) {

            return false;
        }

        return savedOtp.equals(otp);
    }

    // =========================================
    // DELETE OTP
    // =========================================
    public boolean deleteOtp(String email) {

        Connection conn = null;

        String query = "DELETE FROM otp WHERE email = ?";

        try {

            conn = mysql.openConnection();

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, email);

            int rowsDeleted = ps.executeUpdate();

            return rowsDeleted > 0;

        } catch (SQLException e) {

            System.out.println("Delete OTP Error: " + e.getMessage());

        } finally {

            mysql.closeConnection(conn);
        }

        return false;
    }
}