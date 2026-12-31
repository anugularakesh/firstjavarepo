package classroom;

class bankAccount {
    static int nextAccountNumber = 1001;

    int accountNumber;
    String holderName;
    String mobileNumber;
    String ifscCode;
    double balance;

    void setDetails(String name, String mobile, String ifsc, double amount) {
        accountNumber = nextAccountNumber++;
        holderName = name;
        mobileNumber = mobile;
        ifscCode = ifsc;
        balance = amount;
    }

    void printDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("IFSC Code: " + ifscCode);
        System.out.println("Balance: " + balance);
        System.out.println();
    }
}

public class bankaccount {
    public static void main(String[] args) {
        bankAccount user1 = new bankAccount();
        bankAccount user2 = new bankAccount();

        user1.setDetails("Ananya", "9876543210", "BANK0001234", 15000);
        user2.setDetails("Rahul", "9123456780", "BANK0005678", 25000);

        user1.printDetails();
        user2.printDetails();
    }
}