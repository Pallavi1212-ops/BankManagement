package com.mits.model;

public class Customer {
	private int cust_id;
	private String cus_name;
	
@Override
	public String toString() {
		return "Customer [cust_id=" + cust_id + ", cus_name=" + cus_name + "]";
	}

public int getCust_id() {
		return cust_id;
	}

	public void setCust_id(int cust_id) {
		this.cust_id = cust_id;
	}

	public String getCus_name() {
		return cus_name;
	}

	public void setCus_name(String cus_name) {
		this.cus_name = cus_name;
	}

public Customer(int cust_id, String cus_name) {
		super();
		this.cust_id = cust_id;
		this.cus_name = cus_name;
	}
}

//public static Customer get(int c_id) {
//	// TODO Auto-generated method stub
//	return null;
//}
//
//}
//class main{
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//
//	}
//}


