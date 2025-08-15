package model.selfemploymentform.taxadvisor;

import jakarta.ws.rs.FormParam;

public class TaxAdvisorFormResponse {

public TaxAdvisorFormResponse()
{

}

public TaxAdvisorFormResponse(
        String name,
        String contactName,
        String streetName,
        Integer houseNumber,
        String suffix,
        String postalCode,
        String city,
        String phoneNumber,
        String regNumber) {
        this.name = name;
        this.contactName = contactName;
        this.streetName = streetName;
        this.houseNumber = houseNumber;
        this.suffix = suffix;
        this.postalCode = postalCode;
        this.city = city;
        this.phoneNumber= phoneNumber;
        this.regNumber = regNumber;
    }
    @FormParam("name")
    private String name;
    @FormParam("contactName")
    private String contactName;

    @FormParam("streetName")
    private String streetName;
    @FormParam("houseNumber")
    private Integer houseNumber;

    @FormParam("suffix")
    private String suffix;
    @FormParam("postalCode")
    private String postalCode;
    @FormParam("city")
    private String city;

    @FormParam("phoneNumber")
    private String phoneNumber;

    @FormParam("regNumber")
    private String regNumber;

    public String getName() {
    return name;
    }
    public String getContactName() {
    return contactName;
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

    public String getPostalCode() {
    return postalCode;
    }

    public String getCity() {
    return city;
    }

    public String getPhoneNumber() {
    return phoneNumber;
    }

    public String getRegNumber() {
    return regNumber;
    }
    }