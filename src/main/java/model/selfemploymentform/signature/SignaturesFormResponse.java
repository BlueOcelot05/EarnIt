package model.selfemploymentform.signature;

import jakarta.ws.rs.FormParam;
import java.util.Date;

public class SignaturesFormResponse {
    public SignaturesFormResponse()
    {

    }

    public SignaturesFormResponse(
            String signature,
            String studentEmail) {
        this.signature = signature;
        this.studentEmail = studentEmail;
    }

    @FormParam("signature")
    private String signature;
    @FormParam("studentEmail")
    private String studentEmail;

    public String getSignature() {
        return signature;
    }
    public String getStudentEmail() {return studentEmail;}
}
