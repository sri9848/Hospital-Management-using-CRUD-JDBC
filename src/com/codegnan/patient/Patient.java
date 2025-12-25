package com.codegnan.patient;

public class Patient {
	private int pid;
	private String pname;
	private String pdisease;
	private long pphone;
	public Patient() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Patient(int pid, String pname, String pdisease, long pphone) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.pdisease = pdisease;
		this.pphone = pphone;
	}

	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public String getPdisease() {
		return pdisease;
	}
	public void setPdisease(String pdisease) {
		this.pdisease = pdisease;
	}
	public long getPphone() {
		return pphone;
	}
	public void setPphone(long pphone) {
		this.pphone = pphone;
	}

	@Override
	public String toString() {
		return "Patient [pid=" + pid + ", pname=" + pname + ", pdisease=" + pdisease + ", pphone=" + pphone + "]";
	}
	
	
}
