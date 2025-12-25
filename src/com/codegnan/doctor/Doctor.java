package com.codegnan.doctor;

public class Doctor {
	private int Did;
	private String dname;
	private String specialist;
	private long dphone;
	
	public Doctor() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Doctor(int did, String dname, String specialist, long dphone) {
		super();
		this.Did = did;
		this.dname = dname;
		this.specialist = specialist;
		this.dphone = dphone;
	}

	public int getDid() {
		return Did;
	}

	public void setDid(int did) {
		this.Did = did;
	}

	public String getDname() {
		return dname;
	}

	public void setDname(String dname) {
		this.dname = dname;
	}

	public String getSpecialist() {
		return specialist;
	}

	public void setSpecialist(String specialist) {
		this.specialist = specialist;
	}

	public long getDphone() {
		return dphone;
	}

	public void setDphone(long dphone) {
		this.dphone = dphone;
	}

	@Override
	public String toString() {
		return "Doctor [did=" + Did + ", dname=" + dname + ", specialist=" + specialist + ", dphone=" + dphone + "]";
	}

	
	
	
	
}
