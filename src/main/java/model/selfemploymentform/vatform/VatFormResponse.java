package model.selfemploymentform.vatform;

import jakarta.ws.rs.FormParam;

public class VatFormResponse {

    @FormParam("turnover")
    private String turnover;

    @FormParam("costs")
    private String costs;

    @FormParam("supplyEU")
    private boolean supplyEU;

    @FormParam("clients")
    private Integer clients;

    @FormParam("vatAddress")
    private String vatAddress;

    @FormParam("streetName")
    private String streetName;

    @FormParam("houseNumber")
    private Integer houseNumber;

    @FormParam("suffix")
    private String suffix;

    @FormParam("postalCode")
    private String postcode;

    @FormParam("city")
    private String city;

    @FormParam("staff")
    private boolean staff;
    @FormParam("studentEmail")
    private String studentEmail;

    public String getTurnover() {
        return turnover;
    }

    public void setTurnover(String turnover) {
        this.turnover = turnover;
    }

    public String getCosts() {
        return costs;
    }

    public void setCosts(String costs) {
        this.costs = costs;
    }

    public boolean isSupplyEU() {
        return supplyEU;
    }

    public void setSupplyEU(boolean supplyEU) {
        this.supplyEU = supplyEU;
    }

    public Integer getClients() {
        return clients;
    }

    public void setClients(Integer clients) {
        this.clients = clients;
    }

    public String getVatAddress() {
        return vatAddress;
    }

    public void setVatAddress(String vatAddress) {
        this.vatAddress = vatAddress;
    }

    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public Integer getHouseNumber() {
        return houseNumber;
    }

    public void setHouseNumber(Integer houseNumber) {
        this.houseNumber = houseNumber;
    }

    public String getSuffix() {
        return suffix;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    public String getPostalCode() {
        return postcode;
    }

    public void setPostalcode(String postcode) {
        this.postcode = postcode;
    }

    public String getCity() {
        return city;
    }
    public boolean getStaff(){
        return staff;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public boolean isStaff() {
        return staff;
    }

    public void setStaff(boolean staff) {
        this.staff = staff;
    }

    public String getStudentEmail(){return studentEmail;}

}
