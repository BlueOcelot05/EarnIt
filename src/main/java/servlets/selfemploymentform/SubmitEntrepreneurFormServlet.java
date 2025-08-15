//package servlets.selfemploymentform;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import dao.selfemploymentform.EntrepreneurFormDao;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//import model.selfemploymentform.EntrepreneurForm;
//
//@WebServlet("/submitEntrepreneurForm")
//public class SubmitEntrepreneurFormServlet extends HttpServlet {
//
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        // Parse request body as JSON and retrieve form data
//        ObjectMapper mapper = new ObjectMapper();
//        EntrepreneurForm formData = mapper.readValue(request.getReader(), EntrepreneurForm.class);
//
//        // Example: Store form data into database using DAO
//        boolean isStored = EntrepreneurFormDao.INSTANCE.storeFormData(formData);
//
//        if (isStored) {
//            response.setStatus(HttpServletResponse.SC_OK);
//        } else {
//            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
//        }
//    }
//}
