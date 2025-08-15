package routes;
import database.WriteOffsDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;



@Path("/writeoffs")
public class WrittingOff {

    @POST
    @FormParam(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getEarnings(@FormParam("email") String email) {
        return Response.ok(WriteOffsDao.INSTANCE.getAllWriteOffs(email)).build();
    }

    //private WriteOffs write = new WriteOffs();
    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public boolean earning(@FormParam("email") String email, @FormParam("money") String money, @FormParam("date") String date, @FormParam("name") String name) {
        return WriteOffsDao.INSTANCE.registerWriteOff(date, Double.valueOf(money), email, name);

    }


    @DELETE
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public void delete(@FormParam("ids") int ids) {
        WriteOffsDao.INSTANCE.deleteWriteoff(ids);
    }

}
