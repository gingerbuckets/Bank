import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        // Dialogue to introduce the user to the Bank
        System.out.println("welcome to jake's international Bank");
        System.out.println();

        // initializing Scanner class
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter how much money you would like to have in your bank account");
        int money = keyboard.nextInt();
        System.out.println("Enter a user Name");
        String Username = keyboard.nextLine();
        System.out.println("Enter a strong password");
        String passcode =  keyboard.nextLine();

        // initializing the bank class
        Bank person1 = new Bank(money, Username,passcode);

    }
}



