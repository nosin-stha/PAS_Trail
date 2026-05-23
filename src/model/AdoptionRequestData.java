package model;

public class AdoptionRequestData {

    private int adoptionID;
    private int adopterID;
    private int petID;

    private String reqFullName;
    private String reqEmail;
    private String reqPhoneNo;
    private String reqStreetAddress;
    private String reqCity;
    private String reqDistrict;

    private String adoptionStatus;

    public AdoptionRequestData(int adoptionID, int adopterID, int petID,
                               String reqFullName, String reqEmail,
                               String reqPhoneNo, String reqStreetAddress,
                               String reqCity, String reqDistrict,
                               String adoptionStatus) {

        this.adoptionID = adoptionID;
        this.adopterID = adopterID;
        this.petID = petID;
        this.reqFullName = reqFullName;
        this.reqEmail = reqEmail;
        this.reqPhoneNo = reqPhoneNo;
        this.reqStreetAddress = reqStreetAddress;
        this.reqCity = reqCity;
        this.reqDistrict = reqDistrict;
        this.adoptionStatus = adoptionStatus;
    }

    public int getAdoptionID() { return adoptionID; }
    public int getAdopterID() { return adopterID; }
    public int getPetID() { return petID; }

    public String getReqFullName() { return reqFullName; }
    public String getReqEmail() { return reqEmail; }
    public String getReqPhoneNo() { return reqPhoneNo; }
    public String getReqStreetAddress() { return reqStreetAddress; }
    public String getReqCity() { return reqCity; }
    public String getReqDistrict() { return reqDistrict; }

    public String getAdoptionStatus() { return adoptionStatus; }
}