package routes.selfemploymentform;

import dao.selfemploymentform.EntrepreneurFormDao;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import model.selfemploymentform.entrepreneurform.EntrepreneurForm;
import model.selfemploymentform.entrepreneurform.EntrepreneurFormResponse;

@Path("/forms")
public class EntrepreneurFormRoute {
    @POST
    @Path("/entrepreneur")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response saveEntrepreneurForm(@BeanParam EntrepreneurFormResponse entrepreneurFormResponse) {
        EntrepreneurForm form = new EntrepreneurForm(entrepreneurFormResponse);
        EntrepreneurFormDao.INSTANCE.saveEntrepreneurForm(form);
        return Response.ok().build();
    }

}


