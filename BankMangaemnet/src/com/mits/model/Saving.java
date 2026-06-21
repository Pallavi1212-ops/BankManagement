package com.mits.model;

public class Saving extends Account {
final double minimalBalance=1000;
	public Saving(int id, String name, Customer customer, double balance) {
		super(id, name, customer, balance);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean Withdraw(double amount) {
		double bal=getBalance();
		if(bal -amount>=minimalBalance)
		{
		bal=bal-amount;
		setBalance(bal);
		return true;
		}
		else
		{
			return false;
		}
	}
	

}
