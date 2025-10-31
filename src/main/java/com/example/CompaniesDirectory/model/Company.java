package com.example.CompaniesDirectory.model;

import jakarta.persistence.*;

@Entity
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "company_seq")
    @SequenceGenerator(
            name = "company_seq",           // name of the generator
            sequenceName = "company_sequence", // database sequence name
            initialValue = 1,               // starting value
            allocationSize = 1              // increment by 1 each time
    )
    private Integer id;
    private String companyname;
    private String location;
    private String industry;

    public Company() {
    }

    public Company(Integer id, String companyname, String location, String industry) {
        this.id = id;
        this.companyname = companyname;
        this.location = location;
        this.industry = industry;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCompanyname() {
        return companyname;
    }

    public void setCompanyname(String companyname) {
        this.companyname = companyname;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    @Override
    public String toString() {
        return "Company{" +
                "id=" + id +
                ", companyname='" + companyname + '\'' +
                ", location='" + location + '\'' +
                ", industry='" + industry + '\'' +
                '}';
    }
}
