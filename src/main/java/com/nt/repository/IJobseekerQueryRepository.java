package com.nt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nt.entity.JobSeekerQuery;

public interface IJobseekerQueryRepository extends JpaRepository<JobSeekerQuery, Integer> {
	//@Query("FROM JobSeekerQuery WHERE  actsal>=:start AND actsal<=:end")//best
	
	@Query("FROM JobSeekerQuery WHERE  expsal>=?1 AND expsal<=?2")
	public List<JobSeekerQuery> searchJobseekersByactsalRange(double start,double end);
	@Query("FROM JobSeekerQuery WHERE  age>=:min AND age<=:max")
	public List<Object[]>searchJobseekerByageRange(int min,int max);

}
