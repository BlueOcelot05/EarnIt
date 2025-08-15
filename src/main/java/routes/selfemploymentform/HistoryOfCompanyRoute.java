package routes.selfemploymentform;

import dao.selfemploymentform.HistoryOfCompanyDao;
import dao.selfemploymentform.PartnerDetailsFormDao;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import model.selfemploymentform.historyofcompany.HistoryOfCompanyForm;
import model.selfemploymentform.historyofcompany.HistoryOfCompanyResponse;
import model.selfemploymentform.partnerdetails.PartnerDetailsForm;
import model.selfemploymentform.partnerdetails.PartnerDetailsFormResponse;

@Path("/forms")
public class HistoryOfCompanyRoute {
    @POST
    @Path("/historyofcompany")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response saveHistoryOfCompanyForm(@BeanParam HistoryOfCompanyResponse historyOfCompanyResponse) {
        HistoryOfCompanyForm form = new HistoryOfCompanyForm(historyOfCompanyResponse);
        HistoryOfCompanyDao.INSTANCE.saveHistoryOfCompanyForm(form);
        return Response.ok().build();
    }

}
