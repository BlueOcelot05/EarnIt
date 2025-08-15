package routes.selfemploymentform;

import dao.selfemploymentform.TaxAdvisorFormDao;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import model.selfemploymentform.taxadvisor.TaxAdvisorForm;
import model.selfemploymentform.taxadvisor.TaxAdvisorFormResponse;

@Path("/forms")
public class TaxAdvisorFormRoute {
    @POST
    @Path("/taxadvisor")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response saveTaxAdvisorForm(@BeanParam TaxAdvisorFormResponse taxAdvisorFormResponse) {
        TaxAdvisorForm form = new TaxAdvisorForm(taxAdvisorFormResponse);
        TaxAdvisorFormDao.INSTANCE.saveTaxAdvisorForm(form);
        return Response.ok().build();
    }

}


