package com.redhat.consulting;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import java.nio.file.Files;
import java.nio.file.Paths;

@Path("/files")
public class FileResource {

    @GET
    @Path("/read")
    public String readFile(@QueryParam("path") String path) throws Exception {
        // Intentionally vulnerable: user-controlled path segment (CWE-22)
        return Files.readString(Paths.get("/var/data/", path));
    }
}
