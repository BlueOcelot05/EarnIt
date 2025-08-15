package routes;
import dao.selfemploymentform.EmploymentFormDao;
import database.DashboardDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Path("/dashboard")
public class DashboardRoute {
    @POST
    @Path("/approval")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getApprovalStatus(@FormParam("email") String email) {
        return Response.ok(EmploymentFormDao.INSTANCE.isFormApproved(email)).build();
    }

    @POST
    @Path("/quarterlydata")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getQuarterlyData(@FormParam("email") String email) {
        List<String> taxIds = calculatePreviousQuarters();
        List<Double> earnings = DashboardDao.INSTANCE.getQuarterlyEarnings(email, taxIds);
        List<Double> writeOffs = DashboardDao.INSTANCE.getQuarterlyWriteOffs(email, taxIds);
        double totalEarnings = earnings.stream().mapToDouble(Double::doubleValue).sum();

        double lastQuarterEarnings = 0;
        double previousQuarterEarnings = 0;
        if (!earnings.isEmpty()) {
            lastQuarterEarnings = earnings.get(0);
            previousQuarterEarnings = earnings.size() > 1 ? earnings.get(1) : 0;
        }
        double vatDue = lastQuarterEarnings * 0.21;

        return Response.ok(new QuarterlyData(earnings, writeOffs, totalEarnings, taxIds, lastQuarterEarnings, previousQuarterEarnings, vatDue)).build();
    }

    private List<String> calculatePreviousQuarters() {
        List<String> quarters = new ArrayList<>();
        LocalDate now = LocalDate.now();
        for (int i = 0; i < 4; i++) {
            int month = now.getMonthValue();
            int year = now.getYear();
            int quarter = (month - 1) / 3 + 1;
            quarters.add(String.format("Q%d-%d", quarter, year));
            now = now.minusMonths(3);
        }
        return quarters;
    }

    public static class QuarterlyData {
        public List<Double> earnings;
        public List<Double> writeOffs;
        public double totalEarnings;
        public List<String> quarters;
        public double lastQuarterEarnings;
        public double previousQuarterEarnings;
        public double vatDue;

        public QuarterlyData(List<Double> earnings, List<Double> writeOffs, double totalEarnings, List<String> quarters, double lastQuarterEarnings, double previousQuarterEarnings, double vatDue) {
            this.earnings = earnings;
            this.writeOffs = writeOffs;
            this.totalEarnings = totalEarnings;
            this.quarters = quarters;
            this.lastQuarterEarnings = lastQuarterEarnings;
            this.previousQuarterEarnings = previousQuarterEarnings;
            this.vatDue = vatDue;
        }
    }
}
