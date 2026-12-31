import java.util.*;
class BankAccount{
    private String account_number;
    private String account_holder;
    private float balance;
    private boolean isOpen;
    
    public BankAccount( String account_number, String account_holder, float balance ){
        this.account_number = account_number;
        this.account_holder = account_holder;
        this.balance = balance;
        isOpen = true;
    }
    public float getBalance(){
        return balance;
    }
    public void print(){
        System.out.println("The Account Number: " + account_number );
        System.out.println("The Account Holder: " + account_holder );
        System.out.println("The Account Balance: " + balance + " L.E");
        System.out.println("Is the Account Open: " + isOpen );
    }

    public void deposit(float added){
        if(!isOpen){
            throw new IllegalStateException("The Account is closed!");
        }
        else if(added <= 0){
            throw new IllegalArgumentException("No value added to make deposit! choose a valid one");
        }
        balance +=added; 
    }
    public void withdraw(float withdrawed){
        if(!isOpen){
            throw new IllegalStateException("The Account is closed!");
        }
        if(withdrawed <= 0){
            throw new IllegalArgumentException("No value added to make withdraw! choose a valid one");
        }
        if(withdrawed > balance){
            throw new IllegalArgumentException(" You cann't withdraw more than "+ balance +" L.E");
        }
        balance-= withdrawed;
    }
    public void close(){
        if(!isOpen){
            throw new IllegalStateException("The Account is already closed");
        }
        if(balance>0){
            throw new IllegalStateException("You cann't close an account before withdraw the money in balance!");
        }
        isOpen = false ;
    }
    public void reopen(){
        if (isOpen){
            throw new IllegalStateException("The Account is already opened");
        }
        isOpen = true ;
    }
}
public class Main{
    public static void main(String[] args){

        // Question 1

        Scanner sc = new Scanner(System.in);
        int n1 = 0;
        int n2 = 0;
        int d =  0;
        int r =  0;
        boolean done1 = false;
        boolean done2 = false;
        System.out.println ("===================================="); 
        System.out.println ("The program 1 beganning"); 
        System.out.println ("===================================="); 
        do{
        try{
            System.out.print("Enter The First Integer: ");
            n1 = sc.nextInt();
            done1 = true;
        }
        catch(InputMismatchException ex){
            System.out.println("Invalid Input!");
            sc.nextLine();
        }
        }while(!done1);

        do{
        try{
            System.out.print("Enter The Second Integer: ");
            n2 = sc.nextInt();
            done2 = true;
        }
        catch(InputMismatchException ex){
            System.out.println("Invalid Input!");
            sc.nextLine();
        }
        }while(!done2);
        
        System.out.println("The Sum: "+ (n1+n2));
        System.out.println("The Difference: " + (n1 - n2));
        System.out.println("The Product: "+ (n1*n2));
        try{
            d = n1/n2;
            r = n1%n2;
            System.out.println("The Quotient: "+ (d));
            System.out.println("The Remainder: "+ (r));
        }
        catch(ArithmeticException ex){
            if(n1 > 0){
                System.out.println("The Quotient: +Infinity");
            }
            else if(n1 < 0){
                System.out.println("The Quotient: -Infinity");
            }
            else if(n1 == 0){
                System.out.println("The Quotient: undefined quantity");
            }
            System.out.println("The Remainder: "+ 0);
        }
        System.out.println ("===================================="); 
        System.out.println ("The program 1 ending"); 
        System.out.println ("===================================="); 

        // Question 2

        double n3 = 0.0;
        double n4 = 0.0;
        boolean done3 = false;
        boolean done4 = false;
        System.out.println ("===================================="); 
        System.out.println ("The program 2 beganning"); 
        System.out.println ("===================================="); 
        do{
        try{
            System.out.print("Enter The First Double number: ");
            n3 = sc.nextDouble();
            done3 = true;
        }
        catch(InputMismatchException ex){
            System.out.println("Invalid Input!");
            sc.nextLine();
        }
        }while(!done3);

        do{
        try{
            System.out.print("Enter The Second Double number: ");
            n4 = sc.nextDouble();
            done4 = true;
        }
        catch(InputMismatchException ex){
            System.out.println("Invalid Input!");
            sc.nextLine();
        }
        }while(!done4);
        
        System.out.println("The Sum: "+ (n3 + n4));
        System.out.println("The Difference: " + (n3 - n4));
        System.out.println("The Product: "+ (n3 * n4));
        System.out.println("The Quotient: "+ (n3 / n4));
        System.out.println("The Remainder: "+ (n3 % n4));
        System.out.println ("===================================="); 
        System.out.println ("The program 2 ending"); 
        System.out.println ("===================================="); 
   
        // Question 3

BankAccount acc1 = new BankAccount("001", "Alice", 500f);
BankAccount acc2 = new BankAccount("002", "Bob", 0f);
System.out.println("=== Initial Accounts ===");
acc1.print();
acc2.print();
// deposit
System.out.println("Depositing 200 to acc1...");
try{acc1.deposit(200f);}
catch(IllegalArgumentException | IllegalStateException ex){System.out.println(ex.getMessage());}
acc1.print();
// deposit
System.out.println("Trying to deposit -50 to acc1...");
try{acc1.deposit(-50f);}
catch(IllegalArgumentException | IllegalStateException ex){System.out.println(ex.getMessage());}
// withdrawal
System.out.println("Withdrawing 100 from acc1...");
try{acc1.withdraw(100f);}
catch(IllegalArgumentException | IllegalStateException ex){System.out.println(ex.getMessage());}

acc1.print();
// withdrawal
System.out.println("Trying to withdraw 10000 from acc1...");
try{acc1.withdraw(10000f);}
catch(IllegalArgumentException | IllegalStateException ex){System.out.println(ex.getMessage());}

// withdrawal
System.out.println("Trying to withdraw -10 from acc1...");
try{acc1.withdraw(-10f);}
catch(IllegalArgumentException | IllegalStateException ex){System.out.println(ex.getMessage());}

// close
System.out.println("Trying to close acc1...");
try{acc1.close();}
catch(IllegalArgumentException | IllegalStateException ex){System.out.println(ex.getMessage());}

// Withdraw
float remaining = acc1.getBalance();
try{acc1.withdraw(remaining);}
catch(IllegalArgumentException | IllegalStateException ex){System.out.println(ex.getMessage());}
acc1.print();
// close
System.out.println("Closing acc1...");
try{acc1.close();}
catch(IllegalArgumentException | IllegalStateException ex){System.out.println(ex.getMessage());}
acc1.print();
// Deposit to closed account
System.out.println("Trying to deposit to closed acc1...");
try{acc1.deposit(100f);}
catch(IllegalArgumentException | IllegalStateException ex){System.out.println(ex.getMessage());}

// Reopen account

System.out.println("Reopening acc1...");
try{acc1.reopen();}
catch(IllegalArgumentException | IllegalStateException ex){System.out.println(ex.getMessage());}
acc1.print();
// Final state
System.out.println("=== Final Account States ===");
acc1.print();
acc2.print();

    }
}
