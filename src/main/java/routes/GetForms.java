package routes;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import dao.selfemploymentform.EmploymentFormDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/getforms")
public class GetForms {
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getform(@FormParam("email") String email) {
        return Response.ok(EmploymentFormDao.INSTANCE.getEmplymentForm(email)).build();
    }
}
