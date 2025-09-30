package BankingApplication;
import java.util.*;

public class Account {
    String name;
    int accno;
    String phnno;
    int bal;
    List<Transactions> transactionHistory;
    public Account(String name, int accno, String phnno, int bal) {
        this.name = name;
        this.accno = accno;
        this.phnno = phnno;
        this.bal = bal;
        this.transactionHistory = new ArrayList<>();
    }
    public String getName(){
        return name;
    }
    public int getBalance() {
        return bal;
    }
    public int getAccno(){
        return accno;
    }
    public String getPhn(){
        return phnno;
    }
    
}
