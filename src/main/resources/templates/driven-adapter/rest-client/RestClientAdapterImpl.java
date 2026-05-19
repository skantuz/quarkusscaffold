package {{basePackage}}.client;

import {{basePackage}}.model.gateways.{{name}}Gateway;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.rest.client.inject.RestClient;

/**
 * Adapter que implementa el gateway del dominio usando el REST Client externo.
 * Configura la URL en application.properties:
 *   {{nameLower}}-client/mp-rest/url=https://api.example.com
 */
@ApplicationScoped
public class {{name}}RestClientAdapter {

    @RestClient
    {{name}}RestClient restClient;

    public String getData() {
        return restClient.getResource();
    }
}
