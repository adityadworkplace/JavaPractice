class Account{
    private static int tacc = 0;

    public static Account createAccount(String name, String dob, long mobile){
        if (name.isBlank()) {
            System.out.println("Name feild empty.");
        } else if (dob.isBlank() || !dob.matches("\\d{2}/\\d{2}/\\d{4}")) {
            System.out.println("Empty or incorect dob.");
        } else if(mobile <1000000000L || mobile >= 10000000000L){
            System.out.println("Incorrect mobile number.");
        } else {
            Account a = new Account(name, dob, mobile);
            return a;
        }
        return null;
    }

    public static int totalAcc(){
        return tacc;
    }

    private String name;
    private String dob;
    private long mobile;
    private int balance = 0;

    {
        System.out.println("Welcome.");
        tacc++;
    }

    Account(String name, String dob, long mobile){
            this.name = name;
            this.dob = dob;
            this.mobile = mobile;
            displayAcc();
    }

    public void displayAcc(){
        System.out.println("Account Name: " + name);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Mobile Number: " + mobile);
        System.out.println("Balance: " + balance);
    }

    public void credit(int sum){
        if (sum > 0) {
            balance+=sum;
        }
    }

    public void debit(int sum){
        if (sum>0) {
            balance-=sum;
        }
    }
}