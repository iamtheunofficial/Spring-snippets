package com.mappings;

import java.util.Set;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.mappings.manytomany.Company;
import com.mappings.manytomany.Location;
import com.mappings.manytomany.ServiceTest;

@SpringBootApplication
public class UnidirectionalMappingsApplication {



   

    
	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(UnidirectionalMappingsApplication.class, args);
	
		//one to one testing
		
//		-> default fetch is eager because only one assocated entity it will use join single query
		
//		CompanyRepo companyRepo = context.getBean(CompanyRepo.class);
//		
//		Location location=new Location("strret1", "street2");
//		Company company = new Company("vishwa", location);
//		companyRepo.save(company);
		
		
		//one to many testing
//		-> default fetch is lazy because it gets multiple associated entites to improve performance
//		-> if it makes eager leads to n+1
		
//		ServiceTest companyRepo = context.getBean(ServiceTest.class);
////		
//		Location location=new Location("strret1", "street2");
////		Location location2=new Location("strret1", "street2");
//
//		Company company = new Company("vishwa", Set.of(location));
////		companyRepo.save(company);
//		companyRepo.get(1).stream().forEach(k->System.out.println(k.getLocation()));
//	
		
		//many to one testing
//		-> default fetch is eager because of only sinlgee associated entity
//		-> but it results in n+1 issue because in one query it gets all main entity and using each id it gets reppective associated entity

		//		ServiceTest test = context.getBean(ServiceTest.class);
//		
//		Company company=new Company("c1");
////		company.setId(10);
//		Location location1=new Location("s1", "s1", company);
//		Location location2=new Location("s2", "s2", company);
//		Location location3=new Location("s3", "s2", company);
////		test.save(location1);
////		test.save(location2);
////		test.save(location3);
//		test.get().forEach(k->System.out.println(k));
		
		
		// many to many 
//		-> default fetch is lazy because of multiple associated entities
//		-> if it makes eager it leads to n+1 problems first get list of main entities then for each entities gets recpective associated entities
		
		ServiceTest test = context.getBean(ServiceTest.class);
		
		
		
		
			Location location1=new Location("s1", "s1");
		Location location2=new Location("s2", "s2");
		Location location3=new Location("s3", "s2");
		
		Company company1=new Company("c1");
		company1.setLocation(Set.of(location1,location2));
		Company company2=new Company("c2");
		company2.setLocation(Set.of(location2,location3));

		Company company3=new Company("c3");
		company3.setLocation(Set.of(location3));
		
//		test.save(company1);
//		test.save(company2);
//		test.save(company3);
		
		test.get().forEach(k->System.out.println(k));

		


		






		
	}

}
