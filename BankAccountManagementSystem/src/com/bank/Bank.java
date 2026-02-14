package com.bank;

public class Bank {
	 private long accountNo;
	  private String Hname;
	  private double balance;
	  public Bank() {
		// TODO Auto-generated constructor stub
	}
	  public long getAccountNo() {
		  return accountNo;
	  }
	  public void setAccountNo(long accountNo) {
		  this.accountNo = accountNo;
	  }
	  public String getHname() {
		  return Hname;
	  }
	  public void setHname(String hname) {
		  Hname = hname;
	  }
	  public double getBalance() {
		  return balance;
	  }
	  public void setBalance(double balance) {
		  this.balance = balance;
	  }
	  
	  @Override
	  public String toString() {
		return "BankAccount [accountNo=" + accountNo + ", Hname=" + Hname + ", balance=" + balance + "]";
	  }
	  
	  
}
