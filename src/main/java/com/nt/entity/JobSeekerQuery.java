package com.nt.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
@Entity

@Data
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor
@Table(name="JPA_Query_JOBSEEKER")
public class JobSeekerQuery {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="Id")
	//@NonNull
	private Integer id;
	@NonNull
	@Column(name="Name")
	private String name;
	@NonNull
	@Column(name="qualif")
	private String qualif;
	@NonNull
	@Column(name="percentage")
	private Double percentage;
	//@NonNull
	//@Transient
	@Column(name="mobile")
	private Long mobileno;
	@NonNull
	@Column(name="addrs")
	private String addrs;
	
	@Column(name="age")
	@NonNull
	private Integer age;
	
	@Column(name="expsal")
	private Double expsal;
	
	@Column(name="actsal")
	private Double actsal;

}
