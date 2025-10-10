package org.hawksoft.jvue21.resources;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

/**
 * Resource for serving the home page of the application.
 */
@Path("/home")
public class HomeResource {

    /**
     * Returns information about the API.
     * The actual home page is served by the AssetsBundle from the root path.
     */
    @GET
    @Produces(MediaType.TEXT_HTML)
    public String getApiInfo() {
        return "<html><body><h1>Jvue21 API</h1><p>The API is available at /api/*</p></body></html>";
    }
}
