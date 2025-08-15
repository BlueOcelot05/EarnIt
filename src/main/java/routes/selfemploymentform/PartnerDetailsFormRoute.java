package routes.selfemploymentform;

import dao.selfemploymentform.EntrepreneurFormDao;
import dao.selfemploymentform.PartnerDetailsFormDao;
import dao.selfemploymentform.TaxAdvisorFormDao;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import model.selfemploymentform.entrepreneurform.EntrepreneurForm;
import model.selfemploymentform.entrepreneurform.EntrepreneurFormResponse;
import model.selfemploymentform.partnerdetails.PartnerDetailsForm;
import model.selfemploymentform.partnerdetails.PartnerDetailsFormResponse;
import model.selfemploymentform.taxadvisor.TaxAdvisorForm;
import model.selfemploymentform.taxadvisor.TaxAdvisorFormResponse;

@Path("/forms")
public class PartnerDetailsFormRoute {
    @POST
    @Path("/partnerdetails")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response savePartnerDetailsForm(@BeanParam PartnerDetailsFormResponse partnerDetailsFormResponse) {
        PartnerDetailsForm form = new PartnerDetailsForm(partnerDetailsFormResponse);
        PartnerDetailsFormDao.INSTANCE.savePartnerDetailsForm(form);
        return Response.ok().build();
    }

}


