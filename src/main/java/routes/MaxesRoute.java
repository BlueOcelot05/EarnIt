package routes;

import database.BookkeepingIncomeDao;
import database.WriteOffsDao;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/maxes")
public class MaxesRoute {
    @GET
    @Path("/earn")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getMaxEarn() {
            int latestId = BookkeepingIncomeDao.INSTANCE.getLastestId();
            System.out.println(latestId);
            return Response.ok(latestId).build();
}
    @GET
    @Path("/tax")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getMaxWriteoff() {
            int latestId = WriteOffsDao.INSTANCE.getLastestId();
            System.out.println(latestId);
            return Response.ok(latestId).build();
    }
}
