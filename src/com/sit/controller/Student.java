package com.sit.controller;

public class Student {
	//declaring public instance variable
	public int sid;
	public String sname;
	public double smarks;
	
	//Below is toString() from object class
	
	
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", smarks=" + smarks + "]";
	}
	
	//parameterised constructor...

	public Student(int sid, String sname, double smarks) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.smarks = smarks;
	}

	
	
	

	
	

	
	}


