package model.selfemploymentform.historyofcompany;

import jakarta.annotation.Nonnull;

public class HistoryOfCompanyForm {

    private HistoryOfCompanyResponse historyOfCompanyResponse;
    private HistoryOfCompanyAdditionalDetails additionalDetails = new HistoryOfCompanyAdditionalDetails();

    public HistoryOfCompanyForm(HistoryOfCompanyResponse historyOfCompanyResponse) {
        this.historyOfCompanyResponse = historyOfCompanyResponse;
    }

    public void setAdditionalDetails(HistoryOfCompanyAdditionalDetails additionalDetails) {
        this.additionalDetails = additionalDetails;
    }

    @Nonnull
    public boolean getNewlyStablished() {
        return historyOfCompanyResponse.getNewlyStablished();
    }

    @Nonnull
    public String getVat() {
        return historyOfCompanyResponse.getVat();
    }

    @Nonnull
    public String getTaxNumber() {
        return historyOfCompanyResponse.getTaxNumber();
    }

    @Nonnull
    public boolean getContinuity() {
        return historyOfCompanyResponse.getContinuity();
    }

    @Nonnull
    public String getStudentEmail() {
        return historyOfCompanyResponse.getStudentEmail();
    }

    @Nonnull
    public String getStaffEmail() {
        return additionalDetails.getStaffEmail();
    }
}
