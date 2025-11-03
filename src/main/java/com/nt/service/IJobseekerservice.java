package com.nt.service;

import java.util.List;

import com.nt.entity.JobSeekerQuery;

public interface IJobseekerservice {
	public List<JobSeekerQuery> showJobseekersByactsalRange(double start,double end);
	public List<Object[]>showJobseekerByageRange(int min,int max);
}
