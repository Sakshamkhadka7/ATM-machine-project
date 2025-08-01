package nabilbank;
import java.text.DecimalFormat;
import java.util.Scanner;

public class Account {
    Scanner input=new Scanner(System.in);
    DecimalFormat moneyFormat=new DecimalFormat("'$'###,##0.00");
    private int customerNumber;
    private int pinNumber;
    private double checkingBalance=0;
    private double savingBalance=0;
    public int setCustomerNumber(int customerNumber){
     this.customerNumber=customerNumber;
     return customerNumber; 
    }

    public int getCustomerNumber(){
        return customerNumber;
    }
   
    public int setPinNumber(int pinNumber){
        this.pinNumber=pinNumber;
        return pinNumber;
    }

    public int getPinNumber(){
        return pinNumber;
    }

    public double getCheckingbalance(){
        return checkingBalance;
    }
    
    public double getSavingbalance(){
        return savingBalance;
    }

    public double calcCheckingbalance(double amount){
        checkingBalance=(checkingBalance-amount);
        return checkingBalance;
    }

    public double calSavingWithDraw(double amount){
        savingBalance=(savingBalance-amount);
        return savingBalance;
    }

    public double calCheckingDeposit(double amount){
        checkingBalance=(checkingBalance +amount);
        return checkingBalance;
    }

    public double calSavingDeposit(double amount){
        savingBalance=(savingBalance + amount);
        return savingBalance;
    }

    public double calCheckingWithDrawInput(double amount){
        checkingBalance=(checkingBalance - amount);
        return checkingBalance;
    }

    public double calSavingWithDrawInput(double amount){
        savingBalance=(savingBalance - amount);
        return savingBalance;
    }

    public void getCheckingWithDrawInput(){
        System.out.println("checking account balance : " +moneyFormat.format(checkingBalance));
        System.out.println("Enter the amount you want to with draw from checking balance :");
        double amount=input.nextDouble();
        if((checkingBalance - amount) >=0 ){
            calCheckingWithDrawInput(amount);
            System.out.println("New Checking account balance :" +checkingBalance);
        }else{
            System.out.println("Balance cannot be negative :");
        }
    }
   
    public void getSavingWithDrawInput(){
        System.out.println("Checking balance : "+moneyFormat.format(savingBalance));
        System.out.println("Enter the amount you want to with draw from saving balance:");

        double amount=input.nextDouble();

        if((savingBalance-amount)>=0){
            calSavingWithDrawInput(amount);
            System.out.println("New saving amount balance is :" +savingBalance);
        }
    }

    public void getCheckingDepositInput(){
        System.out.println("Checking account balance :"+moneyFormat.format(checkingBalance));
        System.out.println("Enter the amount you want to deposit to checking account:");
        double amount=input.nextDouble();
         
        if((checkingBalance + amount)>=0){
            calCheckingDeposit(amount);
            System.out.println("New Checking account balance :" +checkingBalance);
        }else{
            System.out.println("Money cannot be negative ");
        }
    }
    
    public void getSavingDepositInput(){
        System.out.println("Saving account balance : " +moneyFormat.format(savingBalance));
        System.out.println("Enter the amount you want to deposit to saving account :");
        double amount=input.nextDouble();
        if((savingBalance+amount)>=0){
            calCheckingDeposit(amount);
            System.out.println("New saving account balance :" +savingBalance);
        }else{
            System.out.println("Monew cannot be negative");
        }
    }
}
