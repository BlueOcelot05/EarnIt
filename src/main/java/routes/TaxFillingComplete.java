package routes;
import dao.TaxCompleteDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.logging.Logger;
@Path("/taxcomplete")
public class TaxFillingComplete {

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public void completeTaxFilling(@FormParam("quarter") String quarter,@FormParam("email")String email,@FormParam("success") boolean sucess) {
        TaxCompleteDao.INSTANCE.CompleteTax(quarter, email, sucess);
    }
}
