package model.selfemploymentform.entrepreneurform;

import jakarta.annotation.Nonnull;


public class EntrepreneurForm {
    private EntrepreneurFormResponse entrepreneurFormResponse;
    private EntrepreneurFormAdditionalDetails entrepreneurFormAdditionalDetails = new EntrepreneurFormAdditionalDetails();

    public EntrepreneurForm(EntrepreneurFormResponse entrepreneurFormResponse){
        this.entrepreneurFormResponse = entrepreneurFormResponse;
    }


    public void setAdditionalDetails(EntrepreneurFormAdditionalDetails additionalDetails) {
        this.entrepreneurFormAdditionalDetails = additionalDetails;
    }

    @Nonnull
    public String getName() {
        return entrepreneurFormResponse.getName();
    }

    @Nonnull
    public String getStreetName() {
        return entrepreneurFormResponse.getStreetName();
    }

    @Nonnull
    public String getPostCode() {
        return entrepreneurFormResponse.getPostCode();
    }

    @Nonnull
    public String getCity() {
        return entrepreneurFormResponse.getCity();
    }

    @Nonnull
    public Integer getHouseNumber() {
        return entrepreneurFormResponse.getHouseNumber();
    }

    @Nonnull
    public java.sql.Date getBirthDate() {
        return java.sql.Date.valueOf(entrepreneurFormResponse.getBirthDate());

    }

    public String getStudentEmail() {
        return entrepreneurFormResponse.getStudentEmail();
    }

    public String getStaffEmail() {
        return entrepreneurFormAdditionalDetails.getStaffEmail();
    }

    public Integer getBsn() {
        return entrepreneurFormResponse.getBsn();
    }

    public String getSuffix() {
        return entrepreneurFormResponse.getSuffix();
    }

}
