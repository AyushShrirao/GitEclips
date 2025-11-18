package com.nt.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Data;


@Entity
@Data
@Table(name="MP_JPA_DOCTOR")
public class DoctorEntity {
	@Id
	@SequenceGenerator(name="gen1",sequenceName = "DID_SEQ",initialValue = 1,allocationSize = 1)
	@GeneratedValue(generator = "gen1",strategy = GenerationType.SEQUENCE)
//	@GeneratedValue(strategy = GenerationType.IDENTITY)

private Integer did;
	@Column(length=30)
private String dname;


	@Column(length=30)
private String specialization;
	private Double fee;
	
	@Column(length=30)
private String qlfy;
	
//	meta properties
	@Version
	private  Integer updateCount;
	
	@CreationTimestamp
	@Column(updatable = false,insertable = true)
	private LocalDateTime createdOn;
	
	@UpdateTimestamp
	@Column(updatable = true,insertable = false)
	private LocalDateTime lastAccessedOn;
	
     @Column(length = 30)
     private String active_sw = "active";
     
     
 	@Column(length=30 , updatable = false)
 private String createdBy;
 	
 	@Column(length=30,updatable = false)
 	private String updatedBy;
	

}
