package routes.selfemploymentform;

import dao.selfemploymentform.EntrepreneurFormDao;
import dao.selfemploymentform.TaxAdvisorFormDao;
import dao.selfemploymentform.VatFormDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Map;
import model.selfemploymentform.taxadvisor.TaxAdvisorForm;
import model.selfemploymentform.taxadvisor.TaxAdvisorFormResponse;
import model.selfemploymentform.vatform.VatForm;
import model.selfemploymentform.vatform.VatFormResponse;

@Path("/forms")
public class VatRoute {
    @POST
    @Path("/vat")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response saveVatForm(@BeanParam VatFormResponse vatFormResponse) {
        VatForm form = new VatForm(vatFormResponse);
        VatFormDao.INSTANCE.saveVatFormForm(form);
        return Response.ok().build();
    }
    @GET
    @Path("/entrepreneur")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getEntrepreneurForm(@QueryParam("email") String email) {
        Map<String, String> entrepreneurData = EntrepreneurFormDao.INSTANCE.getEntrepreneurForm2(email);
        return Response.ok(entrepreneurData).build();
    }
}
