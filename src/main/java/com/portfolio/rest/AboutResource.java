package com.portfolio.rest;

import java.util.List;

import com.portfolio.entity.About;
import com.portfolio.repository.AboutRepositoryImpl;
import com.portfolio.security.JwtSecured;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/about")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AboutResource {
    private final AboutRepositoryImpl aboutRepository = new AboutRepositoryImpl();

    @GET
    public List<About> getAllAbouts() {
        return aboutRepository.getAllAbouts();
    }

    @PUT
    @Path("/{id}")
    @JwtSecured
    public Response updateAbout(@PathParam("id") int id, About about) {
        try {
            aboutRepository.updateAbout(id, about);
            return Response.ok(about).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la mise à jour du à propos")
                    .build();
        }
    }
}
