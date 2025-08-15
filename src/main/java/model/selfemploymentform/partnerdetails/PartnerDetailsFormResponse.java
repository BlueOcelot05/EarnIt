package model.selfemploymentform.partnerdetails;

import jakarta.ws.rs.FormParam;

public class PartnerDetailsFormResponse {
        public PartnerDetailsFormResponse()
        {

        }

        public PartnerDetailsFormResponse(
                String name,
                String streetName,
                Integer houseNumber,
                String suffix,
                String postalCode,
                String phoneNumber,
                String city,
                String birthDate,
                String bsn) {
            this.name = name;
            this.streetName = streetName;
            this.postalCode = postalCode;
            this.city = city;
            this.houseNumber = houseNumber;
            this.birthDate = birthDate;
            this.suffix = suffix;
            this.phoneNumber = phoneNumber;
            this.bsn = bsn;
        }
        @FormParam("name")
        private String name;

        @FormParam("streetName")
        private String streetName;
        @FormParam("houseNumber")
        private Integer houseNumber;

        @FormParam("suffix")
        private String suffix;
        @FormParam("postalCode")
        private String postalCode;
        @FormParam("city")
        private String city;

        @FormParam("phoneNumber")
        private String phoneNumber;
        @FormParam("birthDate")
        private String birthDate;

        @FormParam("bsn")
        private String bsn;

        public String getName() {
            return name;
        }

        public String getStreetName() {
            return streetName;
        }

        public Integer getHouseNumber() {
            return houseNumber;
        }

        public String getSuffix() {
            return suffix;
        }

        public String getPostCode() {
            return postalCode;
        }

        public String getCity() {
            return city;
        }

        public String getPhoneNumber() {
            return phoneNumber;
        }

        public String getBirthDate() {
            return birthDate;
        }

        public String getBsn() {
            return bsn;
        }
    }