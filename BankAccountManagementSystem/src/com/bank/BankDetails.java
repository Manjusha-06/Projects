package com.bank;

import java.util.ArrayList;
import java.util.Scanner;

public class BankDetails {
	ArrayList<Bank> blist=new ArrayList<>();
   Scanner sc=new Scanner(System.in);
   public void createBankAccount()
   {
	   Bank b=new Bank();
	   System.out.println("Enetr bank account details");
	   long accno=sc.nextLong();
	   sc.nextLine();
	   for(Bank b1:blist)
	   {
		   if(b1.getAccountNo()==accno) {
			   System.out.println("Account number alraedy exists");
			   return;
		   }
			   
	   }
	   b.setAccountNo(accno);
	   
	   System.out.println("Enter the holder name:");
	   b.setHname(sc.nextLine());
	   sc.nextLine();
	   
	   System.out.println("Enter thebalance amount: ");
	   b.setBalance(sc.nextDouble());
	   sc.nextLine();
	   
	   blist.add(b);
	   System.out.println("Account created sucesfully");
   }
   
   public void deposit()
   {
	   long accno=sc.nextLong();
	   for(Bank b1:blist)
	   {
		   if(b1.getAccountNo()==accno)
		   {
			   double amt=sc.nextDouble();
			   if (amt <= 0) {
	                System.out.println("Invalid amount");
	                return;
	            }
			   b1.setBalance(b1.getBalance()+amt);
			   System.out.println("Deposit successful");
	            System.out.println("Updated Balance: " + b1.getBalance());
	            return;
		   }
	   }
	   System.out.println("Account not found");
	   
   }
   
   public void debit() {
	   long accno=sc.nextLong();
	   boolean found=false;
	   for(Bank b2:blist)
	   {
		   if(b2.getAccountNo()==accno)
		   {
			   found=true;
			   double amt=sc.nextDouble();
			   if (amt <= 0) {
	                System.out.println("Invalid amount");
	                return;
	            }
			   if(amt>b2.getBalance())
			   {
				   System.out.println("Money is insufficient");
				   return;
			   }
			   b2.setBalance(b2.getBalance()-amt);
			   System.out.println("The remaining amount after debiting is:"+b2.getBalance());
			   return;
		   }
	   }
	   if(!found)
		   System.out.println("Account not found");
   }
   
   public void viewBalance()
   {
	   long accno=sc.nextLong();
	   boolean found=false;
	   for(Bank b3:blist)
	   {
		   if(b3.getAccountNo()==accno)
		   {
			   found=true;
			   System.out.println("Balance in the account is :"+b3.getBalance());
			   return;
		   }
	   }
	   if(!found)
		   System.out.println("Acount not found");
   }
   
   public void displayAccounts()
   {
	   if(blist.isEmpty())
	   {
	        System.out.println("No accounts available");
	        return;
	    }
	   for(Bank b4:blist)
	   {
		   System.out.println(b4);   
	   }
   }
   
  
}
