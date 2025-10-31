//package com.mappings.onetomany;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import com.mappings.onetomany.repo.CompanyRepo;
//
//@Service
//public class ServiceTest {
//
//	@Autowired
//	CompanyRepo companyRepo;
//	
//	@Transactional
//	public List<Company> get(Integer id) {
//		List<Company>company= companyRepo.findAll();
//company.forEach(k->k.getLocation().size());
//		return company;
//	}
//	
//	public Company save(Company company) {
//		return	companyRepo.save(company);
//		}
//}
