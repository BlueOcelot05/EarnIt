package model.selfemploymentform.employmentform;

import jakarta.ws.rs.FormParam;

public class EmploymentFormResponse {

    public EmploymentFormResponse()
    {

    }
    public EmploymentFormResponse(
            String businessName,
            String streetName,
            String postCode,
            String city,
            Integer houseNumber,
            String startDate,
            String suffix,
            String phoneNumber,
            String website,
            String studentEmail) {
        this.businessName = businessName;
        this.streetName = streetName;
        this.postCode = postCode;
        this.city = city;
        this.houseNumber = houseNumber;
        this.startDate = startDate;
        this.suffix = suffix;
        this.phoneNumber = phoneNumber;
        this.website = website;
        this.studentEmail = studentEmail;
    }

    @FormParam("businessName")
    private String businessName;

    @FormParam("streetName")
    private String streetName;
    @FormParam("postCode")
    private String postCode;
    @FormParam("city")
    private String city;

    @FormParam("houseNumber")
    private Integer houseNumber;
    @FormParam("startDate")
    private String startDate;

    @FormParam("adressuffix")
    private String suffix;

    @FormParam("companyphone")
    private String phoneNumber;

    @FormParam("website")
    private String website;

    @FormParam("studentEmail")
    private String studentEmail;

    public String getBusinessName() {
        return businessName;
    }

    public String getStreetName() {
        return streetName;
    }

    public Integer getHouseNumber() {
        return houseNumber;
    }

    public String getSuffix() {
        return suffix;
    }

    public String getPostCode() {
        return postCode;
    }

    public String getCity() {
        return city;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getWebsite() {
        return website;
    }

    public String getStudentEmail() {return studentEmail;}
}
