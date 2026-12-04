package com.oops;

public class Account {
//controlled access in encapsulation 

	
	private int accountId;
	private String accountHoldername;
	private double balance;
	
	@Override
		public String toString() {
			return  "account =[ accountId = "+ accountId +", accountHoldername = "+accountHoldername+", balance ="+ balance +"]";	
		}
	

	
	
	public Account(int accountId, String accountHoldername, double balance) {
		super();
		this.accountId = accountId;
		this.accountHoldername = accountHoldername;
		this.balance = balance;
	}




	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}
	
	public int getAccountID() {
		return accountId;
	}
	
	public void setAccountHoldername(String accountHoldername) {
		this.accountHoldername = accountHoldername;
	}

	public String getAccountHoldername() {
		return accountHoldername;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public double getBalance() {
		return balance;
	}

    
	

}
