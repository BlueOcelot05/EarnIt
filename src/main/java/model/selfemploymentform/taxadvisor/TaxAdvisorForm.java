package model.selfemploymentform.taxadvisor;

import jakarta.annotation.Nonnull;

public class TaxAdvisorForm {

        private TaxAdvisorFormResponse advisorFormResponse;
        private TaxAdvisorFormAdditionalDetails taxAdvisorFormAdditionalDetails = new TaxAdvisorFormAdditionalDetails();

        public TaxAdvisorForm(TaxAdvisorFormResponse advisorFormResponse){
            this.advisorFormResponse = advisorFormResponse;
        }

        @Nonnull
        public String getName() {
            return advisorFormResponse.getName();
        }

        @Nonnull
        public String getContactName() {
            return advisorFormResponse.getContactName();
        }
        @Nonnull
        public String getStreetName()
        {
            return advisorFormResponse.getStreetName();
        }

        @Nonnull
        public String getPostalCode() {
            return advisorFormResponse.getPostalCode();
        }

        @Nonnull
        public String getCity() {
            return advisorFormResponse.getCity();
        }

        @Nonnull
        public Integer getHouseNumber() {
            return advisorFormResponse.getHouseNumber();
        }

        public String getStudentEmail() {
            return taxAdvisorFormAdditionalDetails.getStudentEmail();
        }

        public String getSuffix() {
        return advisorFormResponse.getSuffix();
    }

    public String getStaffEmail() {
            return taxAdvisorFormAdditionalDetails.getStaffEmail();
        }

        public String getRegNumber() {
            return advisorFormResponse.getRegNumber();
        }


        public String getPhoneNumber() {
            return advisorFormResponse.getPhoneNumber();
        }
    }

