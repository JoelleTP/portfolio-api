package com.portfolio.rest;

import java.util.List;

import com.portfolio.entity.ServiceItem;
import com.portfolio.repository.ServiceItemRepositoryImpl;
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

@Path("/serviceItem")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ServiceItemResource {
    private final ServiceItemRepositoryImpl serviceItemRepository = new ServiceItemRepositoryImpl();

    @GET
    public List<ServiceItem> getAllServiceItem() {
        return serviceItemRepository.getAllServiceItem();
    }

    @POST
    @JwtSecured
    public Response createServiceItem(ServiceItem serviceItem) {
        try {
            serviceItemRepository.createServiceItem(serviceItem);
            return Response.ok(serviceItem).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la création du service")
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    @JwtSecured
    public Response updateServiceItem(@PathParam("id") int id, ServiceItem serviceItem) {
        try {
            serviceItemRepository.updateServiceItem(id, serviceItem);
            return Response.status(Response.Status.CREATED)
                    .entity(serviceItem)
                    .build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la mise à jour du service")
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    @JwtSecured
    public Response deleteServiceItem(@PathParam("id") int id) {
        try {
            serviceItemRepository.deleteServiceItem(id);
            return Response.noContent().build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la suppression du service")
                    .build();
        }
    }
}