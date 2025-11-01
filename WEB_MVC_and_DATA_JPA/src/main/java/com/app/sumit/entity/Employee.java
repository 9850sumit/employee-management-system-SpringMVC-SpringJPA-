package com.app.sumit.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="empTab")
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="eid")
	private int empId;
	@Column(name="ename")
	private String empName;
	@Column(name="egen")
	private String empGen;
	@Column(name="edept")
	private String empDept;
	@Column(name="esal")
	private double empSal;
	@Column(name="eaddr")
	private String empAddr;

}
