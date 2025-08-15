package model.selfemploymentform.partnerdetails;

import jakarta.annotation.Nonnull;
import model.selfemploymentform.entrepreneurform.EntrepreneurFormAdditionalDetails;

public class PartnerDetailsForm {

        private PartnerDetailsFormResponse partnerDetailsResponse;
        private PartnerDetailsFormAdditionalDetails additionalDetails = new PartnerDetailsFormAdditionalDetails();

        public PartnerDetailsForm(PartnerDetailsFormResponse partnerDetailsFormResponse){
            this.partnerDetailsResponse = partnerDetailsFormResponse;
        }


        public void setAdditionalDetails(PartnerDetailsFormAdditionalDetails additionalDetails) {
            this.additionalDetails = additionalDetails;
        }

        @Nonnull
        public String getName() {
            return partnerDetailsResponse.getName();
        }

        @Nonnull
        public String getStreetName() {
            return partnerDetailsResponse.getStreetName();
        }

        @Nonnull
        public String getPostCode() {
            return partnerDetailsResponse.getPostCode();
        }

        @Nonnull
        public String getCity() {
            return partnerDetailsResponse.getCity();
        }

        @Nonnull
        public Integer getHouseNumber() {
            return partnerDetailsResponse.getHouseNumber();
        }

        @Nonnull
        public java.sql.Date getBirthDate() {
            return java.sql.Date.valueOf(partnerDetailsResponse.getBirthDate());

        }

        public String getStudentEmail() {
            return additionalDetails.getStudentEmail();
        }

        public String getStaffEmail() {
            return additionalDetails.getStaffEmail();
        }

        public String getBsn() {
            return partnerDetailsResponse.getBsn();
        }

        public String getSuffix() {
            return partnerDetailsResponse.getSuffix();
        }

        public String getPhoneNumber() {
            return partnerDetailsResponse.getPhoneNumber();
        }
    }