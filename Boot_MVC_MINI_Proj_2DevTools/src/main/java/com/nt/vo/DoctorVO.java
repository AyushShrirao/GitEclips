package com.nt.vo;

import lombok.Data;

@Data
public class DoctorVO {

//	data properties
	
	private Integer did;
	private String dname;
	private String specialization;
	private Double fee;
	private String qlfy ="MBBS"; // here we provide for default value becoz every doc must be at least if user forgot to add any qlfy then the app will automatically by default added by the application
}
