package com.redhat.consulting;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

@Path("/db")
public class SqlResource {

    @GET
    @Path("/user")
    public String findUser(@QueryParam("name") String name) throws Exception {
        Connection conn = DriverManager.getConnection("jdbc:h2:mem:demo;DB_CLOSE_DELAY=-1");
        Statement stmt = conn.createStatement();
        // Intentionally vulnerable: SQL injection via string concatenation (CWE-89)
        stmt.executeQuery("SELECT * FROM users WHERE name = '" + name + "'");
        return "ok";
    }
}
