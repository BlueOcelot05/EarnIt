package routes;
import database.LoginDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/login")
public class   LogInRoute {

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public boolean login(@FormParam("email") String email, @FormParam("password") String password) {
        System.out.println("Received login request with email: " + email + " and password: " + password);
        if (LoginDao.INSTANCE.logging(email, password)){
            return true;
        }
        return false;
    }
}
