package routes;
import database.Sign_upDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/register")
public class SignupRoute {

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public Response register(@FormParam("email") String email, @FormParam("password") String password, @FormParam("name") String name, @FormParam("surname") String surname) {
        try {
            boolean success = Sign_upDao.INSTANCE.signingUp(name, surname, email, password);
            if (success) {
                return Response.ok("{\"status\":\"success\"}").build();
            } else {
                return Response.status(Response.Status.BAD_REQUEST).entity("{\"status\":\"failure\"}").build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("{\"status\":\"error\"}").build();
        }
    }
}
