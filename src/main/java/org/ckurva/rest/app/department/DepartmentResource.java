package org.ckurva.rest.app.department;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@Path("/department")
public class DepartmentResource {

    @Inject
    DepartmentRepository department;

    @Inject
    @RestClient
    EmployeeClient employee;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Department> getAllDepartments() {
        return department.listAll();
    }

    @GET
    @Path("/{id}/info")
    @Produces(MediaType.APPLICATION_JSON)
    public List<EmployeeDTO> getDepartmentById(@PathParam("id") Long id) {
        List<EmployeeDTO> employees = employee.getEmployeeByDeptId(id);
        if (employees == null || employees.isEmpty()) {
            throw new NotFoundException();
        }
        return employees;
    }
}
