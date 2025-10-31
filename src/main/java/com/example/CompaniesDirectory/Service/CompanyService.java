package com.example.CompaniesDirectory.Service;

import com.example.CompaniesDirectory.ExceptionHandling.CompanyNotFound;
import com.example.CompaniesDirectory.Repository.CompanyRepo;
import com.example.CompaniesDirectory.model.Company;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyService {
    @Autowired
    private CompanyRepo Crepo;
    public String registerCompany(Company company){
        Crepo.save(company);
        Optional<Company> company1 = Crepo.findById(company.getId());
        if(company1.isPresent()){
            return "Company details Registered Successfully";
        }
        else{
            throw new CompanyNotFound("Company details are not registered Successfully");
        }

    }
    public List<Company> getCompanybyname(String name){
        List<Company> companies = Crepo.findByCompanyname(name);
        if(companies.isEmpty()) {
            throw new CompanyNotFound("Company not found with this name " +name);
        }
        return companies;
    }
    public List<Company> getCompanybylocation(String location){
        List<Company> companies = Crepo.findByLocation(location);
        if(companies.isEmpty()) {
            throw new CompanyNotFound("Company not found in this  " +location);
        }
        return companies;
    }
    public List<Company> getCompanybyindustry(String industry){
        List<Company> companies = Crepo.findByIndustry(industry);
        if(companies.isEmpty()) {
            throw new CompanyNotFound("Company not found with this Industry name " +industry);
        }
        return companies;
    }
    public List<Company> getCompanybyNameAndLocation(String companyname,String location){
        List<Company> companies = Crepo.findByCompanynameAndLocation(companyname,location);
        if(companies.isEmpty()) {
            throw new CompanyNotFound("Company not found with this name "+companyname+" in "+location);
        }
        return companies;
    }
    public String updateCompanydetails(Integer id,Company company){
        Optional<Company> cname = Crepo.findById(id);
        if(cname.isPresent()){
            Crepo.save(company);
            return "company details are updated successfully";
            //throw new CompanyNotFound("company details are not found for updation");
        }
        else {
            throw new CompanyNotFound("company details are not found for updation");
        }
    }
    public String deleteCompanydetails(String companyname, String location){
        List<Company> cname = Crepo.findByCompanynameAndLocation(companyname,location);
        if(cname.isEmpty()) {
            throw new CompanyNotFound("company details are not found for deletion");
        }
        else{
            Crepo.deleteAllInBatch(cname);
            return "company details are deleted successfully";
        }
    }

}


