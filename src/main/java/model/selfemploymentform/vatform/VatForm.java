package model.selfemploymentform.vatform;

import jakarta.annotation.Nonnull;
import model.selfemploymentform.taxadvisor.TaxAdvisorFormAdditionalDetails;
import model.selfemploymentform.taxadvisor.TaxAdvisorFormResponse;
import org.checkerframework.checker.units.qual.*;

public class VatForm {
    private VatFormResponse vatFormResponse;
    private VatFormAdditionalDetails vatFormAdditionalDetails = new VatFormAdditionalDetails();

    public VatForm(VatFormResponse vatFormResponse){
        this.vatFormResponse = vatFormResponse;
    }

    @Nonnull
    public String getTurnover() {
        return vatFormResponse.getTurnover();
    }

    @Nonnull
    public String getCosts() {
        return vatFormResponse.getCosts();
    }
    @Nonnull
    public String getStreetName()
    {
        return vatFormResponse.getStreetName();
    }

    @Nonnull
    public Integer getClients()
    {
        return vatFormResponse.getClients();
    }


    @Nonnull
    public String getPostalCode() {
        return vatFormResponse.getPostalCode();
    }

    @Nonnull
    public String getCity() {
        return vatFormResponse.getCity();
    }

    @Nonnull
    public Integer getHouseNumber() {
        return vatFormResponse.getHouseNumber();
    }

    public String getStudentEmail() {
        return vatFormResponse.getStudentEmail();
    }

    public String getSuffix() {
        return vatFormResponse.getSuffix();
    }

    public String getStaffEmail() {
        return vatFormAdditionalDetails.getStaffEmail();
    }

    public boolean getSupplyEU() {
        return vatFormResponse.isSupplyEU();
    }

    public boolean getStaff()
    {
        return vatFormResponse.getStaff();
    }

    public String getVatAddress()
    {
        return vatFormResponse.getVatAddress();
    }
}
