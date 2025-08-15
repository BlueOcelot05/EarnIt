package routes;

import database.NotificationsDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import model.Notification;
import java.util.List;

@Path("/notifications")
public class NotificationsRoute {

    @GET
    @Path("/{email}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getNotifications(@PathParam("email") String email) {
        try {
            List<Notification> notificationList = NotificationsDao.INSTANCE.getNotifications(email);
            List<Map<String, String>> responseList = new ArrayList<>();

            for (Notification notification : notificationList) {
                Map<String, String> map = new HashMap<>();
                map.put("text", notification.getText());
                map.put("date", notification.getFormattedDate());
                responseList.add(map);
            }
            return Response.ok(responseList).build();

        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"Internal Server Error\"}")
                    .type(MediaType.APPLICATION_JSON)
                    .build();
        }
    }
}