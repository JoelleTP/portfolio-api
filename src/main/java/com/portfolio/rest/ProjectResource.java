package com.portfolio.rest;

import com.portfolio.entity.Project;
import com.portfolio.repository.ProjectRepositoryImpl;
import com.portfolio.security.JwtSecured;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/projects")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProjectResource {

    private final ProjectRepositoryImpl projectRepository = new ProjectRepositoryImpl();

    @GET
    public List<Project> getAllProject() {
        return projectRepository.getAllProject();
    }

    @POST
    @JwtSecured
    public Response createProject(Project project) {
        try {
            projectRepository.createProject(project);
            return Response.status(Response.Status.CREATED)
                    .entity(project)
                    .build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la création du projet")
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    @JwtSecured
    public Response updateProject(@PathParam("id") int id, Project project) {
        try {
            projectRepository.updateProject(id, project);
            return Response.ok(project).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la mise à jour du projet")
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    @JwtSecured
    public Response deleteProject(@PathParam("id") int id) {
        try {
            projectRepository.deleteProject(id);
            return Response.noContent().build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la suppression du projet")
                    .build();
        }
    }
}
