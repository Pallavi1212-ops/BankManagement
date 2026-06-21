package com.mits.view;

import java.util.Scanner;

import com.mits.controler.BankService;

public class BankMangementApp {

	public static void main(String[] args) {
		BankService bankservice=new BankService();
Scanner sc=new Scanner(System.in);
int service=0;
do {
System.out.println("Select the Services");
System.out.println("1.Create Customer");
System.out.println("2.Create Account");
System.out.println("3.Withdraw");
System.out.println("4.Deposit");
System.out.println("5.View Balance");
System.out.println("6.View Account");
System.out.println("7.Exit");
System.out.println("======================================");
 service=sc.nextInt();
switch(service)
{
case 1->{
	System.out.println("Enter Id");
	int id=sc.nextInt();
	sc.nextLine();
	System.out.println("Enter Name");
	String name=sc.nextLine();
	bankservice.createCustomer(id, name);
	break;
}
case 2->{

	System.out.println("Enter the Customer Id");
	int c_id=sc.nextInt();
	System.out.println("AccountId");
	int ac_id=sc.nextInt();
	sc.nextLine();
	System.out.println("Bank Name");
	String name1=sc.nextLine();
	System.out.println("Account type");
	String type=sc.nextLine();
	System.out.println("Balance");
	double balance=sc.nextDouble();	
	bankservice.createAccount(c_id,ac_id,name1,type,balance);
	//break;
}
case 3->{
	System.out.println("Enter the Account_id");
	int acc_id=sc.nextInt();
	System.out.println("Enter amount to withdraw");
	double amount=sc.nextDouble();
	bankservice.createWtihdraw(acc_id,amount);
	//break;
}
case 4->
{
	System.out.println("Enter the Account_id");
	int account_id=sc.nextInt();
	System.out.println("Enter amount to withdraw");
	double amount1=sc.nextDouble();
	bankservice.createdeposit(account_id,amount1);
	//break;
}
case 5->{
	System.out.println("Enter the Accounr_id");
	int accc_id=sc.nextInt();
	bankservice.createViewBalance(accc_id);
	//break;
	
}
case 6->{

	System.out.println("Enter the Account_id");
int sccc=sc.nextInt();
sc.nextLine();
bankservice.createViewProfile(sccc);
//break;
}
case 7->{
	System.out.println("Thank you!-------");
	//break;
}
default ->
{
	System.out.println("invalid service");
}
}
	}while(service!=7);





sc.close();



	}

}
