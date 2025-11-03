package com.nt.runners;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.service.IJobseekerservice;


@Component
public class JobSeekerTestRunners implements CommandLineRunner {

    
@Autowired	
private IJobseekerservice jobservice;

  
	@Override
	public void run(String... args) throws Exception {
		
		//jobservice.showJobseekersByactsalRange(50000, 200000).forEach(System.out::println);
		
		jobservice.showJobseekerByageRange(20, 30).forEach(row->{
			System.err.println(Arrays.toString(row));
		});
	}	

}
