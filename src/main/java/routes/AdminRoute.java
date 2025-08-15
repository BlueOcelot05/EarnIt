package routes;

import dao.selfemploymentform.EmploymentFormDao;
import database.CommentDao;
import database.LoginDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/admin")
public class AdminRoute {

    @POST
    @Path("/login")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public boolean login(@FormParam("email") String email, @FormParam("password") String password) {
        System.out.println(
                "Received login request with email: " + email + " and password: " + password);
        if (LoginDao.INSTANCE.admin(email, password)) {
            return true;
        }
        return false;
    }

    @POST
    @Path("/forms")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getforms(@FormParam("how") String how) {
        return Response.ok(EmploymentFormDao.INSTANCE.getallemploymentforms(Integer.parseInt(how)))
                .build();
    }

    @POST
    @Path("/comment")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public void makecomment(@FormParam("formid") String formid, @FormParam("text") String text) {
        CommentDao.INSTANCE.addcomment(text, formid);
    }

    @POST
    @Path("/specific")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSpecificForm(@FormParam("email") String email) {
       return Response.ok(EmploymentFormDao.INSTANCE.getspecificform(email)).build();
    }
    @POST
    @Path("/approved")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public void approvedForm(@FormParam("email")String email) {
        EmploymentFormDao.INSTANCE.approveEmploymentForm(email);
    }
}
