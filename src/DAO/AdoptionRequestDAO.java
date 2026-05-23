package DAO;

import database.Db;
import database.MySqlConnector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.AdoptionRequestData;

public class AdoptionRequestDAO {

    private final Db db = new MySqlConnector();

    public List<AdoptionRequestData> getRequestsByAdopter(int adopterID) {

        List<AdoptionRequestData> list = new ArrayList<>();

        Connection conn = db.openConnection();

        String sql = "SELECT * FROM AdoptionRequests WHERE adopterID = ? ORDER BY adoptionID DESC";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, adopterID);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                AdoptionRequestData req = new AdoptionRequestData(
                        rs.getInt("adoptionID"),
                        rs.getInt("adopterID"),
                        rs.getInt("petID"),
                        rs.getString("reqFullName"),
                        rs.getString("reqEmail"),
                        rs.getString("reqPhoneNo"),
                        rs.getString("reqStreetAddress"),
                        rs.getString("reqCity"),
                        rs.getString("reqDistrict"),
                        rs.getString("adoptionStatus")
                );

                list.add(req);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.closeConnection(conn);
        }

        return list;
    }
}