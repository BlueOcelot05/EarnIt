package routes.selfemploymentform;

import database.CommentDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import dao.selfemploymentform.EmploymentFormDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.xml.stream.events.Comment;
import model.selfemploymentform.employmentform.EmploymentForm;
import model.selfemploymentform.employmentform.EmploymentFormAdditionalDetails;
import model.selfemploymentform.employmentform.EmploymentFormResponse;
import utils.Utils;

@Path("/forms")
public class EmploymentFormRoute {
    @POST
    @Path("/employment")
    public Response saveDetails(@BeanParam EmploymentFormResponse employmentFormResponse) {
        EmploymentForm form = new EmploymentForm(employmentFormResponse);
        EmploymentFormDao.INSTANCE.saveEmploymentForm(form);
        return Response.ok().build();
    }
}