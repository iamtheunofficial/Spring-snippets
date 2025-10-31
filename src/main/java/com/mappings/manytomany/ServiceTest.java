package com.mappings.manytomany;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mappings.manytomany.repo.CompanyRepo;

@Service
public class ServiceTest {

	@Autowired
	CompanyRepo companyRepo;

	public void save(Company company) {
		companyRepo.save(company);
	}

	@Transactional
	public List<Company> get() {
		 List<Company> all = companyRepo.findAll();
//		 all.forEach(k->k.getLocation().size());return all;
		 return all;
	}
}
