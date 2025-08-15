package routes;
import dao.selfemploymentform.EmploymentFormDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/Staff")

public class Staffview {


    @POST
    @Path("/company")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public Response staffview(@FormParam("email") String email){
        return Response.ok(EmploymentFormDao.INSTANCE.getEmplymentForm(email)).build();
    }
}
