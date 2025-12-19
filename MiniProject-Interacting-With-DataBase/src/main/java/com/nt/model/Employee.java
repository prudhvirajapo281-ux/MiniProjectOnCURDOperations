package com.nt.model;

import java.io.Serializable;

import lombok.Data;

@Data
public class Employee implements Serializable {

	private static final long serialVersionUID = 1L;
	private Integer empno;
	private String ename;
	private String desg;
	private Double salary;
	private Integer deptno;
}
