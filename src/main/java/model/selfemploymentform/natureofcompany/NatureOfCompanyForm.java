package model.selfemploymentform.natureofcompany;

import jakarta.annotation.Nonnull;

public class NatureOfCompanyForm {

    private NatureOfCompanyResponse natureOfCompanyResponse;
    private NatureOfCompanyAdditionalDetails natureOfCompanyAdditionalDetails;

    public NatureOfCompanyForm(NatureOfCompanyResponse natureOfCompanyResponse) {
        this.natureOfCompanyResponse = natureOfCompanyResponse;
    }

    @Nonnull
    public String getDescription() {
        return natureOfCompanyResponse.getDescription();
    }

    @Nonnull
    public String getStudentEmail(){return natureOfCompanyResponse.getStudentEmail();}

    @Nonnull
    public String getStaffEmail(){return natureOfCompanyAdditionalDetails.getStaffEmail();}
}