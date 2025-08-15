//package dao.selfemploymentform;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import model.selfemploymentform.AdvisorForm;
//
//import java.io.File;
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.List;
//
//public enum AdvisorFormDao {
//    INSTANCE;
//
//    private static final String FORMS_JSON = "path/to/advisor_forms.json"; // Path to store forms JSON file
//    private List<AdvisorForm> advisorForms = new ArrayList<>();
//
//    // Method to store form data
//    public boolean storeFormData(AdvisorForm form) {
//        advisorForms.add(form);
//        try {
//            saveFormsToJson();
//            return true;
//        } catch (IOException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    // Method to retrieve all stored forms
//    public List<AdvisorForm> getAllForms() {
//        return advisorForms;
//    }
//
//    // Method to save forms to JSON file
//    private void saveFormsToJson() throws IOException {
//        ObjectMapper mapper = new ObjectMapper();
//        mapper.writeValue(new File(FORMS_JSON), advisorForms);
//    }
//}
