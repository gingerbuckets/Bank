
public class Bank {

    private int money;
    private String username;
    private String password;
    private boolean loopManager;

    public Bank() {
        money = 0;
        username = "N/A";
        password = "N/A";

    }

    public Bank(int dollars, String UName, String Passcode) {
        money = dollars;
        username = UName;
        password = Passcode;

    }

    private int getMoney() {
        return money;
    }

    private String getUsername() {
        return username;
    }

    private String getPassword() {
        return password;
    }

    public void DisplayMoney(String CorrectPassword) {
        loopManager = true;
        while (loopManager) {
            System.out.println("Enter your Password:");
            if (CorrectPassword.equals(getUsername())) {
                System.out.println(getMoney());
                loopManager = false;
            } else {
                System.out.println("Incorrect Password:");
            }


        }
    }

}
