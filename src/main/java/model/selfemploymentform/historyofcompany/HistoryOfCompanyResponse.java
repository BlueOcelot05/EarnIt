package model.selfemploymentform.historyofcompany;

import jakarta.ws.rs.FormParam;

public class HistoryOfCompanyResponse {

    public HistoryOfCompanyResponse() {
    }

    public HistoryOfCompanyResponse(
            boolean newlyStablished,
            String vat,
            String taxNumber,
            boolean continuity,
            String studentEmail) {
        this.newlyStablished = newlyStablished;
        this.vat = vat;
        this.taxNumber = taxNumber;
        this.continuity = continuity;
        this.studentEmail = studentEmail;
    }

    @FormParam("newlyStablished")
    private boolean newlyStablished;

    @FormParam("vat")
    private String vat;

    @FormParam("taxNumber")
    private String taxNumber;

    @FormParam("continuity")
    private boolean continuity;
    @FormParam("studentEmail")
    private String studentEmail;


    public boolean getNewlyStablished() {
        return newlyStablished;
    }

    public String getVat() {
        return vat;
    }

    public String getTaxNumber() {
        return taxNumber;
    }

    public boolean getContinuity() {
        return continuity;
    }
    public String getStudentEmail(){return studentEmail;}

}
