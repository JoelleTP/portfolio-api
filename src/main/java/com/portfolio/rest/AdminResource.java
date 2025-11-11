package com.portfolio.rest;

import com.portfolio.entity.Admin;
import com.portfolio.entity.LoginRequest;
import com.portfolio.entity.LoginResponse;
import com.portfolio.repository.AdminRepositoryImpl;
import com.portfolio.security.JwtUtil;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/admin")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AdminResource {

    private final AdminRepositoryImpl adminRepository = new AdminRepositoryImpl();

    @POST
    @Path("/login")
    public Response login(LoginRequest loginRequest) {
        String username = loginRequest.getUsername();
        String password = loginRequest.getPassword();

        Admin admin = adminRepository.checkAdmin(username, password);
        if (admin == null) {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("Utilisateur ou mot de passe inconnu").build();
        }

        String token = JwtUtil.generateToken(username);
        LoginResponse response = new LoginResponse();
        response.setToken(token);
        return Response.ok(response).build();
    }
}