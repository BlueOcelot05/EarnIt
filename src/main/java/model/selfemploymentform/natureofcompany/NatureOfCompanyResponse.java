package model.selfemploymentform.natureofcompany;

import jakarta.ws.rs.FormParam;

public class NatureOfCompanyResponse {

    private String description;
    private String studentEmail;

    public NatureOfCompanyResponse() {
    }

    public NatureOfCompanyResponse(String description, String studentEmail) {
        this.description = description;
        this.studentEmail = studentEmail;
    }

    public String getDescription() {
        return description;
    }

    public String getStudentEmail(){return studentEmail;};
    public void setDescription(String description) {
        this.description = description;
    }
}