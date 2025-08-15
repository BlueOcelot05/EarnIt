package routes;
import database.WalkthroughDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/walkthrough")
public class WalkthroughtRoute {


    @POST
    @Path("/totalmoney")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getEarn(@FormParam("taxId") String taxid, @FormParam("email") String email){
        return Response.ok(WalkthroughDao.INSTANCE.getTotalEarnings(email, taxid)).build();
    }

    @Path("/taxdue")
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getTaxes(@FormParam("taxId") String taxid, @FormParam("email") String email){
        return Response.ok(WalkthroughDao.INSTANCE.getTaxDue(email, taxid)).build();
    }
}
