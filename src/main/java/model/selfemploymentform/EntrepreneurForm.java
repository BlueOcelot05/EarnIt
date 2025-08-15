//package model.selfemploymentform;
//
//import java.time.LocalDate;
//
//public class EntrepreneurForm implements Form {
//    private String formId;
//    private String name;
//    private String address1;
//    private String address2;
//    private String telephone;
//    private LocalDate dateOfBirth;
//    private String bsn;
//
//    // Constructors (if needed)
//    public EntrepreneurForm() {
//    }
//
//    public EntrepreneurForm(String formId, String name, String address1, String address2, String telephone, LocalDate dateOfBirth, String bsn) {
//        this.formId = formId;
//        this.name = name;
//        this.address1 = address1;
//        this.address2 = address2;
//        this.telephone = telephone;
//        this.dateOfBirth = dateOfBirth;
//        this.bsn = bsn;
//    }
//
//    // Getters and Setters
//    public String getFormId() {
//        return formId;
//    }
//
//    public void setFormId(String formId) {
//        this.formId = formId;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getAddress1() {
//        return address1;
//    }
//
//    public void setAddress1(String address1) {
//        this.address1 = address1;
//    }
//
//    public String getAddress2() {
//        return address2;
//    }
//
//    public void setAddress2(String address2) {
//        this.address2 = address2;
//    }
//
//    public String getTelephone() {
//        return telephone;
//    }
//
//    public void setTelephone(String telephone) {
//        this.telephone = telephone;
//    }
//
//    public LocalDate getDateOfBirth() {
//        return dateOfBirth;
//    }
//
//    public void setDateOfBirth(LocalDate dateOfBirth) {
//        this.dateOfBirth = dateOfBirth;
//    }
//
//    public String getBsn() {
//        return bsn;
//    }
//
//    public void setBsn(String bsn) {
//        this.bsn = bsn;
//    }
//
//    @Override
//    public String getFormData() {
//        // Convert the form data to a string representation (e.g., JSON or other format)
//        return String.format("Form ID: %d, Name: %s, Address1: %s, Address2: %s, Telephone: %s, Date of Birth: %s, BSN: %s",
//                             formId, name, address1, address2, telephone, dateOfBirth.toString(), bsn);
//    }
//
//    @Override
//    public void setFormData(String formData) {
//        // Assuming the formData is a JSON string or similar, parse it and set the fields accordingly
//        // For simplicity, let's assume it's a comma-separated string
//        String[] parts = formData.split(",");
//        this.formId = String.valueOf(Integer.parseInt(parts[0].split(":")[1].trim()));
//        this.name = parts[1].split(":")[1].trim();
//        this.address1 = parts[2].split(":")[1].trim();
//        this.address2 = parts[3].split(":")[1].trim();
//        this.telephone = parts[4].split(":")[1].trim();
//        this.dateOfBirth = LocalDate.parse(parts[5].split(":")[1].trim());
//        this.bsn = parts[6].split(":")[1].trim();
//    }
//}
