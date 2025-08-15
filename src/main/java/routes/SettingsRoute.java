package routes;

import database.DeleteAccountDao;
import database.RegisterStudentDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/settings")
public class SettingsRoute {


    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response updateSettings(@FormParam("email") String email) {
        // Update settings logic here
        return Response.ok(RegisterStudentDao.INSTANCE.getStudent(email)).build();
    }

    @DELETE
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public void deleteaccount(@FormParam("email") String email) {
        DeleteAccountDao.INSTANCE.deleting(email);
    }
}
