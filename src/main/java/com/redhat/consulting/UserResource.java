package com.example;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import java.io.BufferedReader;
import java.io.InputStreamReader;

@Path("/util")
public class UserResource {

    @GET
    @Path("/ping")
    public String pingHost(@QueryParam("ip") String ip) {
        StringBuilder output = new StringBuilder();
        try {
            // CRÍTICO (CWE-78 - Inyección de comandos del OS):
            // Si el usuario envía "8.8.8.8; cat /etc/passwd", ejecutará el segundo comando.
            String command = "ping -c 1 " + ip;
            Process p = Runtime.getRuntime().exec(command);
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