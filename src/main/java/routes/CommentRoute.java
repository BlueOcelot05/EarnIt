package routes;

import database.CommentDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
@Path("/comments")
public class CommentRoute {
    @POST
    @Path("/employment")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getComment(@FormParam("email")String email) {
        return Response.ok(CommentDao.INSTANCE.getComment(email)).build();
    }
}
