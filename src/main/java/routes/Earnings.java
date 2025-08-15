package routes;
import database.BookkeepingIncomeDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/earnings")
public class Earnings {


    @POST
    @FormParam(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getEarnings(@FormParam("email") String email) {
        return Response.ok(BookkeepingIncomeDao.INSTANCE.getAllEarinings(email)).build();
    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public boolean earning(@FormParam("email") String email, @FormParam("money") String money, @FormParam("date") String date) {
        return BookkeepingIncomeDao.INSTANCE.registerIncome(date, Double.valueOf(money), email);

    }
    @DELETE
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public void delete(@FormParam("ids") int ids) {
        BookkeepingIncomeDao.INSTANCE.deleteIncome(ids);
    }


}
