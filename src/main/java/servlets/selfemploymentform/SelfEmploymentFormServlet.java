//package servlets.selfemploymentform;
//
//import dao.selfemploymentform.FormDao;
//import model.selfemploymentform.employmentform.EmploymentForm;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//import java.time.LocalDate;
//
//@WebServlet("/submitSelfEmploymentForm")
//public class SelfEmploymentFormServlet extends HttpServlet {
//
//    private final FormDao formDao = FormDao.INSTANCE;
//
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        // Retrieve form data from request parameters
//        String tradeName = request.getParameter("tradeName");
//        String streetName = request.getParameter("streetName");
//        String houseNumber = request.getParameter("houseNumber");
//        String addressSuffix = request.getParameter("addressSuffix");
//        String postalCode = request.getParameter("postalCode");
//        String city = request.getParameter("city");
//        LocalDate companyStartDate = LocalDate.of(
//                Integer.parseInt(request.getParameter("companyStartYear")),
//                Integer.parseInt(request.getParameter("companyStartMonth")),
//                Integer.parseInt(request.getParameter("companyStartDate"))
//        );
//        String companyPhone = request.getParameter("companyPhone");
//        String companyWebsite = request.getParameter("companyWebsite");
//        String legalForm = request.getParameter("legalForm"); // Assuming single legal form selection
//
//        // Create SelfEmploymentForm object
//        EmploymentForm form = new EmploymentForm();
//        form.setFormId(null); // TODO MOCHAMED
//        form.setBusinessName(tradeName);
//        form.setStreetName(streetName);
//        form.setHouseNumber(houseNumber + " " + addressSuffix);
//        form.setPostCode(postalCode);
//        form.setCity(city);
//        form.setStartDate(companyStartDate);
//        form.setStudentEmail(null); // Assuming this is handled separately or left empty
//        form.setStaffEmail(null); // Assuming this is handled separately or left empty
//
//        // Submit form to database using FormDao
//        boolean success = formDao.submitSelfEmploymentForm(form);
//
//        if (success) {
//            // Redirect or send response indicating successful form submission
//            response.sendRedirect("/success.html");
//        } else {
//            // Handle form submission failure (e.g., redirect to error page)
//            response.sendRedirect("/error.html");
//        }
//    }
//}
