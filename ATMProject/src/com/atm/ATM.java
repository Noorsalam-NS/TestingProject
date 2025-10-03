package com.atm;

import java.util.Scanner;

public class ATM {
	float balance;
	
	int pin=2306;
	public void checkPin() {

	Scanner sc =new Scanner(System.in);
	System.out.println("enter your pin");
	int enteredpin=sc.nextInt();
	
	if(enteredpin==pin) {
		menu();
	}
	else {
		System.out.println("enter a valid pin number");
	}checkPin();
}
	public void menu() {
			System.out.println("1.check account blance");
			System.out.println("2.withdraw money");
			System.out.println("3.deposit money");
			System.out.println("4.exit");
			
			Scanner sc= new Scanner(System.in);
			System.out.println("choose your option");
			int opt = sc.nextInt();
			
			if(opt==1) {
				checkBalance();
			}else if(opt==2) {
				withdrawMoney();
				
			}else if(opt==3) {
				depositMoney();
			}
			else if(opt==4) {
				exit();
			}else {
				System.out.println("choose a correct option");
			}
		}
	
	     public void checkBalance() {
	    	 System.out.println("Balance "+balance);
	    	 System.out.println("your transaction is completed");
	    	 menu();
	    	     }
		public void withdrawMoney() {
			System.out.println("enter amount to withdraw");
			Scanner sc=new Scanner(System.in);
			int amount =sc.nextInt();
			if(amount>balance) {
				System.out.println("insufficient balance");
			}else {
				balance=balance-amount;
			}
			System.out.println("amount withdraw succesfully");
	   	 System.out.println("your transaction is completed");
	
			menu();
		}
		public void depositMoney() {
			System.out.println("enter amount to deposit");
			Scanner sc=new Scanner(System.in); 
			float amount =sc.nextFloat();
			
			balance=amount+balance;
			System.out.println("amount deposited successfully");
	   	 System.out.println("your transaction is completed");
	
			menu();
		}
				public void exit() {
					System.out.println("Exited");
				}
	
	
}