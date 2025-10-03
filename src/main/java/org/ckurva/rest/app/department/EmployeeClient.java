package org.ckurva.rest.app.department;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/repository/ssr/emp")
@RegisterRestClient
@Produces(MediaType.APPLICATION_JSON)
public interface EmployeeClient {

    @GET
    @Path("/dept/{deptId}")
    List<EmployeeDTO> getEmployeeByDeptId(@PathParam("deptId") Long deptId);
}