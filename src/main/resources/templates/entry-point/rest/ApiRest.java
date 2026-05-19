package {{basePackage}}.api;

import {{basePackage}}.model.{{entityName}};
import {{basePackage}}.usecase.{{entityNameLower}}.{{entityName}}UseCase;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Path("/api/v1/{{entityNameLower}}s")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "{{entityName}}", description = "API de {{entityName}}")
public class ApiRest {

    @Inject
    {{entityName}}UseCase {{entityNameLower}}UseCase;

    @GET
    @Operation(summary = "Listar todos")
    public List<{{entityName}}> findAll() {
        return {{entityNameLower}}UseCase.findAll();
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Buscar por ID")
    public Response findById(@PathParam("id") String id) {
        return {{entityNameLower}}UseCase.findById(id)
            .map(entity -> Response.ok(entity).build())
            .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    @POST
    @Operation(summary = "Crear")
    public Response create({{entityName}} entity) {
        {{entityName}} created = {{entityNameLower}}UseCase.create(entity);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Eliminar por ID")
    public Response deleteById(@PathParam("id") String id) {
        {{entityNameLower}}UseCase.delete(id);
        return Response.noContent().build();
    }
}
