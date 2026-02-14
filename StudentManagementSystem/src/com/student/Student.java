package com.student;

public class Student {

	private  String Sname;
	private int idno;
	private String dname;
	private int marks;
	
	public Student() {
		// TODO Auto-generated constructor stub
	}

	public String getSname() {
		return Sname;
	}

	public void setSname(String sname) {
		Sname = sname;
	}

	public int getIdno() {
		return idno;
	}

	public void setIdno(int idno) {
		this.idno = idno;
	}

	public String getDname() {
		return dname;
	}

	public void setDname(String dname) {
		this.dname = dname;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}
	

	@Override
	public String toString() {
		return "Student [Sname=" + Sname + ", idno=" + idno + ", dname=" + dname + ", marks=" + marks + "]";
	}

	
	
	
	
}
