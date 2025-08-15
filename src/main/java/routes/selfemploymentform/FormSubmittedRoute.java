package routes.selfemploymentform;

import dao.selfemploymentform.EmploymentFormDao;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import utils.PDFgenerator;
import utils.Utils;

@Path("/forms")
public class FormSubmittedRoute {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("formStatus")
    public Response getFormStatus(@QueryParam("email") String email) {
      //  EmploymentFormDao.INSTANCE.approveEmploymentForm(email);
        String pdfFileName = "form_" + email.replaceAll("[^a-zA-Z0-9]", "_") + ".pdf";
        String pdfPath = "http://localhost:8080/earnit5/api/resources/" + pdfFileName; // Path relative to the web server's root

        // Ensure the PDF is generated
        PDFgenerator pdfGenerator = new PDFgenerator();
        pdfGenerator.generatePDF(email);


        Map<String, Object> response = new HashMap<>();
        response.put("isApproved", true);
        response.put("pdfPath", pdfPath);

        return Response.ok(response).build();
    }

    @GET
    @Path("downloadPdf")
    @Produces("application/pdf")
    public Response downloadPdf(@QueryParam("email") String email) {
        byte[] pdfData = null;
        try (Connection connection = Utils.getConnection()) {
            String query = "SELECT pdf_data FROM pdf_files WHERE email = ?";
            try (PreparedStatement ps = connection.prepareStatement(query)) {
                ps.setString(1, email);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        pdfData = rs.getBytes("pdf_data");
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        if (pdfData == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("PDF not found for email: " + email).build();
        }

        return Response.ok(pdfData).header("Content-Disposition", "attachment; filename=\"form_" + email + ".pdf\"").build();
    }
}