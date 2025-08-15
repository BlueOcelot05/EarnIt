package routes.selfemploymentform;

import dao.selfemploymentform.NatureOfCompanyDao;
import dao.selfemploymentform.PartnerDetailsFormDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import model.selfemploymentform.natureofcompany.NatureOfCompanyForm;
import model.selfemploymentform.natureofcompany.NatureOfCompanyResponse;
import model.selfemploymentform.partnerdetails.PartnerDetailsForm;
import model.selfemploymentform.partnerdetails.PartnerDetailsFormResponse;

@Path("/forms")
public class NatureOfCompanyRoute {

    @POST
    @Path("/natureofcompany")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public Response saveNatureOfCompanyForm(@FormParam("description") String description, @FormParam("studentEmail") String studentEmail) {
        NatureOfCompanyResponse response = new NatureOfCompanyResponse(description,studentEmail);
        NatureOfCompanyForm form = new NatureOfCompanyForm(response);
        NatureOfCompanyDao.INSTANCE.saveNatureOfCompanyForm(form);
        return Response.ok().build();
    }
}