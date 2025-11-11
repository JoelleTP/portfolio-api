package com.portfolio.rest;

import java.util.List;

import com.portfolio.entity.Formation;
import com.portfolio.repository.FormationRepositoryImpl;
import com.portfolio.security.JwtSecured;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/formation")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FormationResource {
    private final FormationRepositoryImpl formationRepository = new FormationRepositoryImpl();

    @GET
    public List<Formation> getAllFormations() {
        return formationRepository.getAllFormations();
    }

    @POST
    @JwtSecured
    public Response createFormation(Formation formation) {
        try {
            formationRepository.createFormation(formation);
            return Response.status(Response.Status.CREATED)
                    .entity(formation)
                    .build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la création de la formation")
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    @JwtSecured
    public Response updateFormation(@PathParam("id") int id, Formation formation) {
        try {
            formationRepository.updateFormation(id, formation);
            return Response.ok(formation).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la mise à jour de la formation")
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    @JwtSecured
    public Response deleteFormation(@PathParam("id") int id) {
        try {
            formationRepository.deleteFormation(id);
            return Response.noContent().build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la suppression de la formation")
                    .build();
        }
    }
}
