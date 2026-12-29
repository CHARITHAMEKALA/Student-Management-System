package com.example.monolithicstudent.department;

import jakarta.persistence.*;

@Entity
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String departmentName;
    private String hod;

    public Department() {}

    public Department(String departmentName, String hod) {
        this.departmentName = departmentName;
        this.hod = hod;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }
    public String getHod() { return hod; }
    public void setHod(String hod) { this.hod = hod; }
}
