package com.mits.model;

public class Current extends Account{
final double overDraft=-5000;
	public Current(int id, String name, Customer customer, double balance) {
		super(id, name, customer, balance);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean Withdraw(double amount) {
		double bal=getBalance();
		if(bal-amount>=overDraft)
		{
			bal-=amount;
			setBalance(bal);
			return true;
		}
		else {
			return false;	
		}
		
	}

}
