package model.selfemploymentform.signature;

public class SignaturesFormAdditionalDetails {
    private String formId;
    private String studentEmail="kolonos@gmail.com";
    private String staffEmail = "staff@gmail.com";


    public String getFormId() {
        return formId;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public String getStaffEmail() {
        return staffEmail;
    }

    public void setFormId(String formId) {
        this.formId = formId;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }

    public void setStaffEmail(String staffEmail) {
        this.staffEmail = staffEmail;
    }

}
