package com.redhat.consulting;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api")
public class DeserializationResource {

    private final ObjectMapper mapper = new ObjectMapper();

    @POST
    @Path("/import")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response importJson(String body) throws Exception {
        // Intentionally vulnerable with jackson-databind 2.9.8 (CWE-502)
        mapper.enableDefaultTyping();
        Object obj = mapper.readValue(body, Object.class);
        return Response.ok(String.valueOf(obj)).build();
    }
}
