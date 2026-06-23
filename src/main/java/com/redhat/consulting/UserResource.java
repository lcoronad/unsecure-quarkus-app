package com.redhat.consulting;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * Clase anotada
 **/
@Path("/util")
public class UserResource {

    @GET
    @Path("/ping")
    public String pingHost(@QueryParam("ip") String ip) {
        StringBuilder output = new StringBuilder();
        try {
            String command = "ping -c 1 " + ip;
            Process p = Runtime.getRuntime().exec(command); //Revisar
            p.waitFor();
            
            BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }
        } catch (Exception e) {
            return "Error";
        }
        return output.toString();
    }
}
