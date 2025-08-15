package model.selfemploymentform.employmentform;

import jakarta.annotation.Nonnull;

public class EmploymentForm {
    private EmploymentFormResponse employmentFormResponse;
    private EmploymentFormAdditionalDetails additionalDetails=new EmploymentFormAdditionalDetails();

    public EmploymentForm(EmploymentFormResponse employmentFormResponse){
        this.employmentFormResponse = employmentFormResponse;

    }


    public void setAdditionalDetails(EmploymentFormAdditionalDetails additionalDetails) {
        this.additionalDetails = additionalDetails;
    }

    @Nonnull
    public String getBusinessName() {
        return employmentFormResponse.getBusinessName();
    }

    @Nonnull
    public String getStreetName() {
        return employmentFormResponse.getStreetName();
    }

    @Nonnull
    public String getPostCode() {
        return employmentFormResponse.getPostCode();
    }

    @Nonnull
    public String getCity() {
        return employmentFormResponse.getCity();
    }

    @Nonnull
    public Integer getHouseNumber() {
        return employmentFormResponse.getHouseNumber();
    }

    @Nonnull
    public java.sql.Date getStartDate() {
        return java.sql.Date.valueOf(employmentFormResponse.getStartDate());

    }

    public String getStudentEmail() {
        return employmentFormResponse.getStudentEmail();
    }

    public String getStaffEmail() {
        return additionalDetails.getStaffEmail();
    }

    public String getWebsite() {
        return employmentFormResponse.getWebsite();
    }

    public String getSuffix() {
        return employmentFormResponse.getSuffix();
    }

    public String getPhoneNumber() {
        return employmentFormResponse.getPhoneNumber();
    }
}
