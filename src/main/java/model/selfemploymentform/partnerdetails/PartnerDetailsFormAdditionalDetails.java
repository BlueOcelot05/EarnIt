package model.selfemploymentform.partnerdetails;

public class PartnerDetailsFormAdditionalDetails {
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
