package routes.selfemploymentform;

import jakarta.ws.rs.Path;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import javax.activation.MimetypesFileTypeMap;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.GET;

@Path("/resources")
public class DownloadResource {

    private static final String FILE_PATH = "C:\\Users\\adoma\\Documents\\earnit5_\\resources\\";  // Replace with actual file path

    @GET
    @Path("/{filename}")
    public Response downloadPdf(@PathParam("filename") String filename) {
        String filePath = FILE_PATH + filename;

        File file = new File(filePath);
        if (!file.exists()) {
            return Response.status(Response.Status.NOT_FOUND).entity("File not found: " + filename).build();
        }

        // Set content type based on file extension
        String mimeType = new MimetypesFileTypeMap().getContentType(file);

        // Create a stream from the file
        InputStream fileStream;
        try {
            fileStream = new FileInputStream(file);
        } catch (FileNotFoundException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Error reading file: " + filename).build();
        }

        // Build the response with dynamic filename based on email
        String email = "example@example.com";  // Replace with actual email retrieval logic
        return Response.ok(fileStream, mimeType)
                .header("Content-Disposition", "attachment; filename=\"form_" + email + ".pdf\"")
                .build();
    }
}
