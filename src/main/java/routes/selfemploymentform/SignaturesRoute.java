package routes.selfemploymentform;

import dao.selfemploymentform.PartnerDetailsFormDao;
import dao.selfemploymentform.SignaturesDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import model.selfemploymentform.natureofcompany.NatureOfCompanyForm;
import model.selfemploymentform.natureofcompany.NatureOfCompanyResponse;
import model.selfemploymentform.partnerdetails.PartnerDetailsForm;
import model.selfemploymentform.partnerdetails.PartnerDetailsFormResponse;
import model.selfemploymentform.signature.SignaturesForm;
import model.selfemploymentform.signature.SignaturesFormResponse;

@Path("/forms")
public class SignaturesRoute {
    @POST
    @Path("/signatures")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response saveSignaturesForm(@FormParam("signature") String signature, @FormParam("studentEmail") String studentEmail) {
        SignaturesFormResponse response = new SignaturesFormResponse(signature,studentEmail);
        SignaturesForm form = new SignaturesForm(response);
        SignaturesDao.INSTANCE.saveSignaturesForm(form);
        return Response.ok().build();
    }

}