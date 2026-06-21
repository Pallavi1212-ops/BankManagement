package com.mits.controler;

import java.util.HashMap;

import com.mits.model.Account;
import com.mits.model.Current;
import com.mits.model.Customer;
import com.mits.model.Saving;
public class BankService {
	HashMap<Integer,Customer>customers=new HashMap<Integer,Customer>();
	HashMap<Integer,Account>Accounts=new HashMap<Integer,Account>();
	public void createCustomer(int id,String name) {
		Customer customer=new Customer(id,name);
		customers.put(id,customer);
		System.out.println("Customer Created");
	}
	public void createAccount(int c_id, int ac_id, String name, String type, double balance) {
		// TODO Auto-generated method stub
		if(customers.containsKey(c_id))
		{
			if(type.equalsIgnoreCase("saving")) {
				Account account=new Saving(ac_id,name,customers.get(c_id
	),balance);
				Accounts.put(ac_id,account);
				System.out.println("Saving Account created Successfully");
			}
		else {
			if(type.equalsIgnoreCase("current"))
			{
				Account acc=new Current(ac_id,name,customers.get(c_id),balance);
				Accounts.put(ac_id,acc);
				System.out.println("current account successfully created");
			}
			else
			{
			System.out.println("Invalid Account id");
			}
		}
		}
		else {
			System.out.println("invalid customer id");
		}
		
		
	}
	public void createWtihdraw(int acc_id, double amount) {
		// TODO Auto-generated method stub
		if(Accounts.containsKey(acc_id))
		{
			Account account=Accounts.get(acc_id);
			boolean status=account.Withdraw(amount);
			if(status)
			{
				System.out.println("succesfull withdraw");
			}
			else {
				System.out.println("error");
			}		
		}
	}
	public void createdeposit(int account_id, double amount1) {
		// TODO Auto-generated method stub
		if(Accounts.containsKey(account_id))
		{
			Account account=Accounts.get(account_id);
			boolean status=account.deposit(amount1);
			if(status)
			{
				System.out.println("succesfull deposit");
			}
			else {
				System.out.println("error");
			}		
		}
		
	}
	public void createViewBalance(int accc_id) {
		// TODO Auto-generated method stub
		if(Accounts.containsKey(accc_id))
		{
			System.out.println("balance"+Accounts.get(accc_id));
			
		}
		else {
			System.out.println("error");
		}
	}
	public void createViewProfile(int sccc) {
		// TODO Auto-generated method stub
		if(Accounts.containsKey(sccc))
		{
			Account aount=Accounts.get(sccc);
			System.out.println(aount);
			
			
			
		}
		
	}
	
	

}
