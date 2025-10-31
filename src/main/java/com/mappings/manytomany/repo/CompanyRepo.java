package com.mappings.manytomany.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mappings.manytomany.Company;


public interface CompanyRepo extends JpaRepository<Company, Integer>{


}


