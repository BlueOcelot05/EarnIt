package utils;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.ext.Provider;

@Provider
public class RequestFilter implements ContainerRequestFilter {
    /**
     * Filters incoming requests and logs request details.
     * This method is called by the JAX-RS runtime for every incoming request.
     * It logs the request method, URI, and headers to the console.
     * @param requestContext the context of the incoming request, providing
     *                       access to request details such as method, URI,
     *                       and headers.
     */
    @Override
    public void filter(ContainerRequestContext requestContext) {
        System.out.println("Incoming Request:");
        System.out.println("Method: " + requestContext.getMethod());
        System.out.println("URI: " + requestContext.getUriInfo().getRequestUri());
        System.out.println("Headers: " + requestContext.getHeaders());
    }

}