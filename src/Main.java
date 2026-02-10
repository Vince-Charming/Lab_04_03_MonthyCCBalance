public class Main {
    public static void main(String[] args) {

        double balance = 5000.00;
        double interestRate = 0.17;

        double monthOneInterest = balance * interestRate;
        double monthOneBalance = balance + monthOneInterest;

        double monthTwoInterest = monthOneBalance * interestRate;
        double monthTwoBalance = monthOneBalance + monthTwoInterest;

        System.out.println("Starting Balance: $" + balance);
        System.out.println("Interest after Month 1: $" + monthOneInterest);
        System.out.println("Balance after Month 1: $" + monthOneBalance);
        System.out.println("Interest after Month 2: $" + monthTwoInterest);
        System.out.println("Balance after Month 2: $" + monthTwoBalance);
    }
}
