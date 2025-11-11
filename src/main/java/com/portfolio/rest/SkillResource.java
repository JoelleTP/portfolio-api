package com.portfolio.rest;

import java.util.List;

import com.portfolio.entity.Skill;
import com.portfolio.repository.SkillRepositoryImpl;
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

@Path("/skill")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SkillResource {
    private final SkillRepositoryImpl skillRepository = new SkillRepositoryImpl();

    @GET
    public List<Skill> getAllSkills() {
        return skillRepository.getAllSkills();
    }

    @POST
    @JwtSecured
    public Response createSkill(Skill skill) {
        try {
            skillRepository.createSkill(skill);
            return Response.status(Response.Status.CREATED)
                    .entity(skill)
                    .build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la création de la compétence")
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    @JwtSecured
    public Response updateSkill(@PathParam("id") int id, Skill skill) {
        try {
            skillRepository.updateSkill(id, skill);
            return Response.ok(skill).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la mise à jour de la compétence")
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    @JwtSecured
    public Response deleteSkill(@PathParam("id") int id) {
        try {
            skillRepository.deleteSkill(id);
            return Response.noContent().build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la suppression de la compétence")
                    .build();
        }
    }

}
