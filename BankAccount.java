package SIMPLE;

import java.util.Scanner;

class BankAccount {
 private double balance;

 public BankAccount(double initialBalance) {
     this.balance = initialBalance;
 }

 public double getBalance() {
     return balance;
 }

 public boolean withdraw(double amount) {
     if (amount > 0 && amount <= balance) {
         balance -= amount;
         return true;
     }
     return false;
 }

 public boolean deposit(double amount) {
     if (amount > 0) {
         balance += amount;
         return true;
     }
     return false;
 }
}

class ATM {
 private BankAccount account;

 public ATM(BankAccount account) {
     this.account = account;
 }

 public void withdraw(double amount) {
     if (account.withdraw(amount)) {
         System.out.println("Withdrawal successful. Remaining balance: ₹" + account.getBalance());
     } else {
         System.out.println("Insufficient balance or invalid amount.");
     }
 }

 public void deposit(double amount) {
     if (account.deposit(amount)) {
         System.out.println("Deposit successful. New balance: ₹" + account.getBalance());
     } else {
         System.out.println("Invalid deposit amount.");
     }
 }

 public void checkBalance() {
     System.out.println("Your current balance is: ₹" + account.getBalance());
 }
}


