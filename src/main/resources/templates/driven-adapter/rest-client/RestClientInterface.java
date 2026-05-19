package {{basePackage}}.client;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

/**
 * Interfaz del cliente REST externo.
 * Configura la URL base en application.properties:
 *   {{nameLower}}-client/mp-rest/url=https://api.example.com
 */
@Path("/")
@RegisterRestClient(configKey = "{{nameLower}}-client")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface {{name}}RestClient {

    @GET
    @Path("/resource")
    String getResource();
}
