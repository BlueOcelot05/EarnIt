package model.selfemploymentform.entrepreneurform;

import jakarta.ws.rs.FormParam;

public class EntrepreneurFormResponse {
    public EntrepreneurFormResponse()
    {

    }

    public EntrepreneurFormResponse(
            String name,
            String streetName,
            String postCode,
            String city,
            Integer houseNumber,
            String birthDate,
            String suffix,
            Integer bsn,
            String studentEmail) {
        this.name = name;
        this.streetName = streetName;
        this.postCode = postCode;
        this.city = city;
        this.houseNumber = houseNumber;
        this.birthDate = birthDate;
        this.suffix = suffix;
        this.bsn = bsn;
        this.studentEmail = studentEmail;
    }
    @FormParam("name")
    private String name;

    @FormParam("streetname")
    private String streetName;
    @FormParam("housenum")
    private Integer houseNumber;

    @FormParam("suffix")
    private String suffix;
    @FormParam("postalcode")
    private String postCode;
    @FormParam("city")
    private String city;

    @FormParam("birthdate")
    private String birthDate;

    @FormParam("bsn")
    private Integer bsn;
    @FormParam("studentemail")
    private String studentEmail;

    public String getName() {
        return name;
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


    public String getBirthDate() {
        return birthDate;
    }

    public Integer getBsn() {
        return bsn;
    }
    public String getStudentEmail(){ return studentEmail;}
}
