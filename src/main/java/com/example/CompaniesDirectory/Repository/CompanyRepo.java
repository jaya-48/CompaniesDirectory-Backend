package com.example.CompaniesDirectory.Repository;

import com.example.CompaniesDirectory.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompanyRepo extends JpaRepository<Company,Integer> {
    public List<Company> findByCompanyname(String companyname);
    public List<Company> findByLocation(String location);
    public List<Company> findByIndustry(String industry);
    public List<Company> findByCompanynameAndLocation(String companyname,String location);
}
