package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.JobSeekerQuery;
import com.nt.repository.IJobseekerQueryRepository;
@Service
public class JobSeekerQservice implements IJobseekerservice {
	
	@Autowired
	private IJobseekerQueryRepository jobrepo;
	@Override
	public List<JobSeekerQuery> showJobseekersByactsalRange(double start, double end) {
		List<JobSeekerQuery> list = jobrepo.searchJobseekersByactsalRange(start, end);
		return list;
	}
	@Override
	public List<Object[]> showJobseekerByageRange(int min, int max) {
	 return	jobrepo.searchJobseekerByageRange(min, max);
		
	}

}
