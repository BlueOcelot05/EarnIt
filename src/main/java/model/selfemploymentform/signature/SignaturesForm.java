package model.selfemploymentform.signature;

import jakarta.annotation.Nonnull;
import model.selfemploymentform.entrepreneurform.EntrepreneurFormAdditionalDetails;
import model.selfemploymentform.entrepreneurform.EntrepreneurFormResponse;

public class SignaturesForm {
    private SignaturesFormResponse signaturesFormResponse;
    private SignaturesFormAdditionalDetails signaturesFormAdditionalDetails = new SignaturesFormAdditionalDetails();

    public SignaturesForm(SignaturesFormResponse signaturesFormResponse){
        this.signaturesFormResponse = signaturesFormResponse;
    }


    public void setAdditionalDetails(SignaturesFormAdditionalDetails additionalDetails) {
        this.signaturesFormAdditionalDetails = additionalDetails;
    }

    public String getSignature() {
        return signaturesFormResponse.getSignature();
    }

    public String getStudentEmail() {return signaturesFormResponse.getStudentEmail();}


}
