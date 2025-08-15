//package servlets.selfemploymentform;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import dao.selfemploymentform.AdvisorFormDao;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//import model.selfemploymentform.AdvisorForm;
//
//@WebServlet("/submitAdvisorForm")
//public class SubmitAdvisorFormServlet extends HttpServlet {
//
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        // Parse request body as JSON and retrieve form data
//        ObjectMapper mapper = new ObjectMapper();
//        AdvisorForm formData = mapper.readValue(request.getReader(), AdvisorForm.class);
//
//        // Example: Store form data into database using DAO
//        boolean isStored = AdvisorFormDao.INSTANCE.storeFormData(formData);
//
//        if (isStored) {
//            response.setStatus(HttpServletResponse.SC_OK);
//        } else {
//            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
//        }
//    }
//}
