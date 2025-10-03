package org.ckurva.rest.app.department;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Department {
    @Id
    public Long Id;
    public String deptName;
}
