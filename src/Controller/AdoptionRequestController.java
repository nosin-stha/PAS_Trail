package controller;

import DAO.AdoptionRequestDAO;
import java.util.List;
import javax.swing.JPanel;
import model.AdoptionRequestData;
import model.SessionData;
import view.AdoptionRequestCard;

public class AdoptionRequestController {

    private final AdoptionRequestDAO dao = new AdoptionRequestDAO();
    private final JPanel requestPanel;

    public AdoptionRequestController(JPanel requestPanel) {
        this.requestPanel = requestPanel;
    }

    public void loadAdopterRequests() {

        requestPanel.removeAll();

        int adopterID = SessionData.userID;

        List<AdoptionRequestData> requests = dao.getRequestsByAdopter(adopterID);

        for (AdoptionRequestData req : requests) {
            requestPanel.add(new AdoptionRequestCard(req));
        }

        requestPanel.revalidate();
        requestPanel.repaint();
    }
}