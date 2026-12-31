import java.util.*;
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
        System.out.println ("The program beganning"); 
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
        System.out.println ("The program ending"); 
        System.out.println ("===================================="); 

    }
}
