package routes;
import database.RegisterStudentDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/registered")
public class RegisteredRoute {

    @POST
    @Path("/saveDetails")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public void saveDetails(@FormParam("email") String email,
                            @FormParam("bsn") String bsn,
                            @FormParam("btw") String btw,
                            @FormParam("address") String address,
                            @FormParam("postCode") String postCode,
                            @FormParam("phoneNumber") String phoneNumber,
                            @FormParam("house_num") String houseNum,
                            @FormParam("suffix") String suffix,
                            @FormParam("city") String city) {

        RegisterStudentDao.INSTANCE.saveDetails(email, Integer.parseInt(bsn), btw, address, postCode, phoneNumber, houseNum, suffix, city);
    }

    @POST
    @Path("/saveAndApplyForBTW")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public void saveAndApplyForBTW(@FormParam("email") String email,
                                   @FormParam("bsn") String bsn,
                                   @FormParam("address") String address,
                                   @FormParam("postCode") String postCode,
                                   @FormParam("phoneNumber") String phoneNumber,
                                   @FormParam("house_num") String houseNum,
                                   @FormParam("suffix") String suffix,
                                   @FormParam("city") String city) {
        RegisterStudentDao.INSTANCE.saveAndApplyForBTW(email, Integer.parseInt(bsn), address, postCode, phoneNumber, houseNum, suffix, city);
    }
}
