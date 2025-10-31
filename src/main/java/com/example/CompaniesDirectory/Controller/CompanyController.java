package com.example.CompaniesDirectory.Controller;

import com.example.CompaniesDirectory.Repository.CompanyRepo;
import com.example.CompaniesDirectory.Service.CompanyService;
import com.example.CompaniesDirectory.model.Company;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3001")
@RestController
public class CompanyController {
    @Autowired
    private CompanyService Cservice;
    @Autowired
    private CompanyRepo Crepo;


    @PostMapping("/Register")
    public ResponseEntity<String> registerCompany(@RequestBody Company company){
        String msg = Cservice.registerCompany(company);
        return new ResponseEntity<>(msg,HttpStatus.OK);
    }
    @GetMapping("/All")
    public ResponseEntity<List<Company>> getAllCompanies() {
        return new ResponseEntity<>(Crepo.findAll(), HttpStatus.OK);
    }
    @GetMapping("/Getbyname/{name}")
    public ResponseEntity<List<Company>> getCompanybyname(@PathVariable String name){
        List<Company> companies = Cservice.getCompanybyname(name);
        return new ResponseEntity<>(companies,HttpStatus.OK);

    }
    @GetMapping("/Getbylocation/{location}")
    public ResponseEntity<List<Company>> getCompanybylocation(@PathVariable String location){
        List<Company> companies = Cservice.getCompanybylocation(location);
        return new ResponseEntity<>(companies,HttpStatus.OK);

    }
    @GetMapping("/Getbyindustry/{industry}")
    public ResponseEntity<List<Company>> getCompanybyindustry(@PathVariable String industry){
        List<Company> companies = Cservice.getCompanybyindustry(industry);
        return new ResponseEntity<>(companies,HttpStatus.OK);

    }

    @GetMapping("/GetbynameANDLocation/{companyname}/{location}")
    public ResponseEntity<List<Company>> getCompanybyNameAndLocation(@PathVariable String companyname,@PathVariable String location){
        List<Company> companies = Cservice.getCompanybyNameAndLocation(companyname, location);
        return new ResponseEntity<>(companies,HttpStatus.OK);
    }
    @PutMapping("/Update/{id}")
    public ResponseEntity<String> updateCompanydetails(@PathVariable Integer id, @RequestBody Company company){
        String msg= Cservice.updateCompanydetails(id, company);
        return new ResponseEntity<>(msg,HttpStatus.OK);

    }
    @DeleteMapping("/Delete/{companyname}/{location}")
    public ResponseEntity<String> deleteCompanydetails(@PathVariable String companyname,@PathVariable String location){
        String msg= Cservice.deleteCompanydetails(companyname, location);
        return new ResponseEntity<>(msg,HttpStatus.OK);
    }
}
