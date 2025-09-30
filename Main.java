
package BankingApplication;
import java.util.*;

public class Main {
     
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         List<Account> accounts = new ArrayList<>();
        System.out.println("\n\t\t\tBANKING APPLICATION\n");
        System.out.println("1. Create Account");
        System.out.println("2. View Account");
        System.out.println("3. Deposit");
        System.out.println("4. Withdraw");
        System.out.println("5. Transfer");
        System.out.println("6. Check Balance");
        System.out.println("7. List Accounts");
        System.out.println("8. N Transaction");
        System.out.println("9. Exit");
       int choice;
       do{
         System.out.println("Enter your choice: ");
         choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.println("Enter your name: ");
                String name = sc.next();
                System.out.println("Enter your phone number: ");
                String phnno = sc.next();
                System.out.println("Enter acc number: ");
                int accno = sc.nextInt();
                System.out.println("Enter initial amount: ");
                int bal = sc.nextInt();
                Account obja = new Account(name, accno, phnno, bal);
                accounts.add(obja);
                System.out.println("Account created successfully!");
                break;
            case 2:
                System.out.println("Enter your account number: ");
                int accnum = sc.nextInt();
                Proccessing.viewAccount(accnum,accounts);
                
                break;
            case 3:
                System.out.println("Enter your account number: ");
                int accd=sc.nextInt();
                System.out.println("Enter amount to be deposited: ");
                int amtd=sc.nextInt();
                Proccessing.deposit(accd,accounts,amtd);
                break;
            case 4:
                System.out.println("Enter your account number: ");
                int accw=sc.nextInt();
                System.out.println("Enter amount to be withdrawn: ");
                int amtw=sc.nextInt();
                Proccessing.withdraw(accw,accounts,amtw);
                break;
            case 5:
                System.out.println("Enter your account number: ");
                int acc1=sc.nextInt();
                System.out.println("Enter account number to transfer to: ");
                int acc2=sc.nextInt();
                System.out.println("Enter amount to be transferred: ");
                int amtt=sc.nextInt();
                Proccessing.transfer(acc1,acc2,accounts,amtt);
                break;
            case 6:
                System.out.println("Enter your account number: ");
                int accb=sc.nextInt();
                Proccessing.checkBalance(accb,accounts);
                break;
            case 7:
                Proccessing.listAccounts(accounts);
                break;
            case 8:
                System.out.println("Enter Account number: ");
                int acnt =sc.nextInt();
                System.out.println("Enter the number of transactions : ");
                int n=sc.nextInt();
                Proccessing.Ntransactions(acnt, accounts,n);
                break;
            default:
            if(choice!=9)System.out.println("Invalid choice! Please try again.");
            else System.out.println("Thank you");
                break;
        }
       }while(choice!=9);
        
    }
}
