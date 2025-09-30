package BankingApplication;

public class Transactions {
    int amount;
    String type;
    int sacc;
    int racc;

    public Transactions(int amount, String type, int sacc, int racc) {
        this.amount = amount;
        this.type = type;
        this.sacc = sacc;
        this.racc = racc;
    }
    public int getAmount() {
        return amount;
    }
    public String getType() {
        return type;
    }
    public int getSacc() {
        return sacc;
    }
    public int getRacc() {
        return racc;
    }


}
