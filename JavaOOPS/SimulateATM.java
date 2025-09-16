/*Program to Simulate an ATM
Problem Statement: Create a BankAccount class with attributes accountHolder, accountNumber, and balance. Add methods for:
Depositing money.
Withdrawing money (only if sufficient balance exists).
Displaying the current balance.
Explanation: The BankAccount class stores bank account details as attributes. The methods allow interaction with these attributes to modify and view the account's state.
 */

import java.util.Scanner;

class BankAccount{
   Scanner sc=new Scanner(System.in);
   String accountHolder,accountNumber;
   int balance;


   void SetFields(String accountHolder1,String accountNumber1, int balance1){
      balance=balance1;
      accountHolder=accountHolder1;
      accountNumber=accountNumber1;
   }
   void Deposit(){
       
       System.out.print("Enter the amount you wish to deposit: ");
       int deposit=sc.nextInt();
       balance+=deposit;    
       System.out.println();
   }
   
   void Withdraw(){
       System.out.print("Enter the amount you wish to withdraw: ");
       int withdraw=sc.nextInt();
       if(balance>=10000){
        System.out.println(" Withdrawing the amount: "+withdraw);
        balance-=withdraw;
        System.out.println();
       }
       else{
        System.out.println("Insufficient Balance! ");
       }
   }

   void display(){
      
      System.out.print("The Name of the Account Holder is: "+accountHolder+" , the Account Number is: "+accountNumber+" and the current balance is: "+balance);
   }
}
public class SimulateATM {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Please Enter the Name of the Account Holder: ");
        String accountHolder1=sc.next();
        System.out.print("Please Enter the Account Number : ");
        String accountNumber1=sc.next();
        System.out.print("Please Enter the Balance: ");
        int balance1=sc.nextInt();

        System.out.println();
        BankAccount obj=new BankAccount();
        obj.SetFields(accountHolder1, accountNumber1, balance1);
        System.out.println("The Details of your Bank Account are: ");
        obj.display();
        System.out.println();
        System.out.print("Do you wish to deposit amount in your account? Enter yes if you wish to deposit the amount: ");
        String input=sc.next();
        if(input.equals("yes")){
           obj.Deposit();
        }
        System.out.print("Do you wish to Withdraw some amount from your account? Enter yes if you wish to withdraw the amount: ");
        String input1=sc.next();
        if(input.equals("yes")){
           obj.Withdraw();
        }
        System.out.println("The Updated Bank Details are: ");
        obj.display();


    }
}
