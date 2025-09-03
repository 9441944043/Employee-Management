package com.demo.Employee.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private int eid;
    @Column
    private String ename;

    @Column
    private int eyear;

    @Column 
    private double salary;

    @Column
    private String eaddress; 

    
    public Employee() {

    }


	public Employee(int eid, String ename, int eyear, double salary, String eaddress) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.eyear = eyear;
		this.salary = salary;
		this.eaddress = eaddress;
	}


	public int getEid() {
		return eid;
	}


	public void setEid(int eid) {
		this.eid = eid;
	}


	public String getEname() {
		return ename;
	}


	public void setEname(String ename) {
		this.ename = ename;
	}


	public int getEyear() {
		return eyear;
	}


	public void setEyear(int eyear) {
		this.eyear = eyear;
	}


	public double getSalary() {
		return salary;
	}


	public void setSalary(double salary) {
		this.salary = salary;
	}


	public String getEaddress() {
		return eaddress;
	}


	public void setEaddress(String eaddress) {
		this.eaddress = eaddress;
	}


	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", eyear=" + eyear + ", salary=" + salary + ", eaddress="
				+ eaddress + "]";
	}
}