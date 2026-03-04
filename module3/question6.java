package module3;
class bankAcc {
    int accNo; double balance;
    void deposit(double amt){
        balance += amt;
        System.out.println("Deposited: "+ amt);
    }
    void withdraw(double amt){
        if(balance >= amt){
            balance -= amt;
            System.out.println("Withdrawn: "+amt);
        }
        else {
            System.out.println("Insufficient balance");
        }
    }
    void display() {
        System.out.println("Account Number: "+accNo);
        System.out.println("Balance: "+balance);
    }
}
public class question6 {
    public static void main(String[] args) {
        bankAcc acc=new bankAcc();
        acc.accNo=1235;
        acc.balance=6000;
        acc.display();
        acc.deposit(1000);
        acc.withdraw(2000);
        acc.display();
    }
}
