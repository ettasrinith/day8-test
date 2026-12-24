class account {
    int balance;
}

public class q3 {
    public static void main(String[] args) {
        account x = new account();
        x.balance = 100;

        account y = x;
        y.balance = 500;
        System.out.println(x.balance); // first print

        y = new account();
        y.balance = 1;
        System.out.println(x.balance); // second print
    }
}