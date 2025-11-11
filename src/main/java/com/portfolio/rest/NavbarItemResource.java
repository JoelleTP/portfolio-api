package com.portfolio.rest;

import java.util.List;

import com.portfolio.entity.NavbarItem;
import com.portfolio.repository.NavbarItemRepository;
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

@Path("/navbar")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class NavbarItemResource {
    private final NavbarItemRepository navbarRepository = new NavbarItemRepository();

    @GET
    public List<NavbarItem> getAllNavbarItems() {
        return navbarRepository.getAllNavbarItem();
    }

    @POST
    @JwtSecured
    public Response createNavbarItem(NavbarItem navbarItem) {
        try {
            navbarRepository.createNavbarItem(navbarItem);
            return Response.status(Response.Status.CREATED)
                    .entity(navbarItem)
                    .build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la création de l'item de la navbar")
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    @JwtSecured
    public Response updateNavbarItem(@PathParam("id") int id, NavbarItem navbarItem) {
        try {
            navbarRepository.updateNavbarItem(id, navbarItem);
            return Response.ok(navbarItem).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la mise à jour de l'item de la navbar")
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    @JwtSecured
    public Response deleteNavbarItem(@PathParam("id") int id) {
        try {
            navbarRepository.deleteNavbarItem(id);
            return Response.noContent().build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la suppression de l'item de la navbar")
                    .build();
        }
    }
}