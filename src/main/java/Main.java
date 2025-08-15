//import dao.StaffDao;
//import dao.EarningsDao;
//import dao.selfemploymentform.FormDao;
//import dao.StudentDao;
//import model.Student;
//import utils.Utils;
//
//import java.io.IOException;
//import java.sql.Connection;
//import java.sql.SQLException;
//
//public class Main {
//    public static void main(String[] args) {
//        try (Connection connection = Utils.getConnection()) {
//            // Create instances of DAOs
//            StaffDao staffDao = StaffDao.INSTANCE;
//            EarningsDao earningsDao = EarningsDao.INSTANCE;
//            FormDao formDao = FormDao.INSTANCE;
//            StudentDao studentDao = StudentDao.INSTANCE;
//
//            // Load initial data (if needed)
//            staffDao.load();
//            earningsDao.load();
//            formDao.load();
//            studentDao.load();
//
//            // Example: Retrieving earnings by user ID
//            double earnings = earningsDao.getEarningsByUserId(1);
//            System.out.println("Earnings for user ID 1: " + earnings);
//
//            // Example: Submitting a form
//            boolean isFormSubmitted = formDao.submitForm(1, "Form data here");
//            System.out.println("Form submitted: " + isFormSubmitted);
//
//            // Example: Adding a new student
//            Student newStudent = new Student(null, "Alice", "alice@example.com", 20, "Computer Science", 2);
//            studentDao.addStudent(newStudent);
//            System.out.println("Added student: " + newStudent);
//
//            // Save changes to JSON files
//            staffDao.save();
//            earningsDao.save();
//            formDao.save();
//            studentDao.save();
//
//            // Example: Getting total number of students
//            int totalStudents = studentDao.getTotalStudents();
//            System.out.println("Total students: " + totalStudents);
//
//        } catch (SQLException | IOException e) {
//            e.printStackTrace();
//        }
//    }
//}
