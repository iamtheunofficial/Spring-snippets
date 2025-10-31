package com.mappings.manytomany.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mappings.manytomany.Location;


public interface LocationRepo extends JpaRepository<Location, Integer> {

}


