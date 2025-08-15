//package selfemploymentform.dao;
//
//import dao.selfemploymentform.EntrepreneurFormDao;
//import model.selfemploymentform.EntrepreneurForm;
//
//import java.time.LocalDate;
//
//public class EntrepreneurFormDaoTest {
//    public static void main(String[] args) {
//        EntrepreneurForm form = new EntrepreneurForm("1","John Doe", "123 Main St", "Apt 4", "555-1234", LocalDate.of(1990, 1, 1), "123456789");
//        EntrepreneurFormDao.INSTANCE.storeFormData(form);
//
//        // Assuming that the `id` is generated as a UUID or some unique text
//        String id = "1"; // Replace this with the actual id
//
//        // Fetch and print form data
//        EntrepreneurForm fetchedForm = EntrepreneurFormDao.INSTANCE.getFormData(id);
//        if (fetchedForm != null) {
//            System.out.println("Fetched Form: " + fetchedForm);
//        } else {
//            System.out.println("No form found with id: " + id);
//        }
//    }
//}
