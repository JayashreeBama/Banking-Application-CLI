package BankingApplication;
import java.util.*;
public class Proccessing {
    public static void deposit(int accnum, List<Account> accounts, int amt){
        boolean found=false;
        for(Account obj:accounts){
            if(obj.getAccno()==accnum){
                obj.bal+=amt;
                System.out.println("Amount deposited successfully!");
                found=true;
                break;
            }
        } if(!found){
            System.out.println("Account not found!");
        }
    }
    public static void viewAccount(int accnum, List<Account> accounts) {
        boolean found = false;
                for (Account obj : accounts) {
                    if (obj.getAccno() == accnum) {
                        System.out.println("Account Details:");
                        System.out.println("Name: " + obj.getName());
                        System.out.println("Account Number: " + obj.getAccno());
                        System.out.println("Phone Number: " + obj.getPhn());
                        System.out.println("Balance: " + obj.getBalance());
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Account not found!");
                }
    }
    public static void withdraw(int accnum , List<Account> accounts, int amt){
        boolean found=false;
        for(Account obj:accounts){
            if(obj.getAccno()==accnum){
                if(obj.getBalance()<amt){
                    System.out.println("Insufficient balance!");
                }
                else{
                    obj.bal-=amt;
                    System.out.println("Amount withdrawn successfully!\n Available balance: "+obj.getBalance());
                }
                found=true;
                break;
            }
        }
        if(!found){
            System.out.println("Account not found!");
        }
    }
    public static void transfer(int sacc, int racc, List<Account> accounts, int amt){
        boolean founds=false;
        boolean foundr=false;
        Account sender=null;
        Account receiver=null;
        for(Account obj:accounts){
            if(obj.getAccno()==sacc){
                founds=true;
                sender=obj;
            }
            if(obj.getAccno()==racc){
                foundr=true;
                receiver=obj;
            }
        }
        if(!founds){
            System.out.println("Sender account not found!");
            return;
        }
        if(!foundr){
            System.out.println("Receiver account not found!");
            return;
        }
        if(sender.getBalance()<amt){
            System.out.println("Insufficient balance in sender account!");
            return;
        }
        sender.bal-=amt;
        receiver.bal+=amt;
        Transactions t = new Transactions(amt, "send", sacc, racc);
        sender.transactionHistory.add(t);
        Transactions t1 = new Transactions(amt, "receive", sacc, racc);
        receiver.transactionHistory.add(t1);
        System.out.println("Amount transferred successfully!\n Sender available balance: "+sender.getBalance());
    }
    public static void checkBalance(int accnum, List<Account> accounts){
        boolean found=false;
        for(Account obj:accounts){
            if(obj.getAccno()==accnum){
                System.out.println("Available balance: "+obj.getBalance());
                found=true;
                break;
            }
        }
        if(!found){
            System.out.println("Account not found!");
        }
    }
    public static void listAccounts(List<Account> accounts){
        if(accounts.size()==0){
            System.out.println("No accounts found!");
            return;
        }
        System.out.println("List of accounts:");
        for(Account obj:accounts){
            System.out.println("Name: "+obj.getName()+" | Account Number: "+obj.getAccno()+" | Phone Number: "+obj.getPhn()+" | Balance: "+obj.getBalance());
        }
    }
    public static void Ntransactions(int accnum, List<Account> accounts, int n){
        boolean found=false;
        for(Account obj:accounts){
            if(obj.getAccno()==accnum){
                found=true;
                if(obj.transactionHistory.size()==0){
                    System.out.println("No transactions found!");
                    return;
                }
                System.out.println("Last "+n+" transactions:");
                int start=Math.max(0,obj.transactionHistory.size()-n);
                for(int i=start;i<obj.transactionHistory.size();i++){
                    Transactions t=obj.transactionHistory.get(i);
                    System.out.println("Type: "+t.getType()+" | Amount: "+t.getAmount()+" | From Account: "+t.getSacc()+" | To Account: "+t.getRacc());
                }
                break;
            }
        }
        if(!found){
            System.out.println("Account not found!");
        }
    }
}
