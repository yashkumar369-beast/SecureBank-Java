package BANK;
import java.util.Scanner;
public class bankModel {
    public static void main(String[] args){
    //Objects Creation
        bankWork process = new bankWork();
        Scanner sc = new Scanner(System.in);
    //Account Detail Variables declaration
        int ID;
        int Password;
    //Action Variables declaration
        int deposit;
        int withdraw;
    //Options for the user
        System.out.println("\nSelect an option by typing the Index number :");
        System.out.println("1. Make a New Account\n2. Log in to your Existing Account");
        int choice2 = sc.nextInt();
        //Processing the option user chose
        switch (choice2) {
            //New Account Making
            case 1 : {
                System.out.print("\nMake your ID (Number only) : ");
                ID = sc.nextInt();
                process.setId(ID);
    
                System.out.print("Make your Password (Number only) : ");
                Password = sc.nextInt();
                process.setPassword(Password);

                System.out.println("\nYou have Successfully made an account!");
            }
            //Verification + Transaction Process
            case 2 : {
                System.out.print("\nEnter your ID : ");
                int ID2 = sc.nextInt();
                System.out.print("Enter your Password : ");
                int Password2 = sc.nextInt();
                if (process.accountIdCheck(ID2) && process.accountPasswordCheck(Password2)){
                    do{
                        System.out.println("\nChoose an option by typing the number of the Index :");
                        System.out.println("0. EXIT\n1. Check Balance\n2. Deposit Money\n3. Withdraw Money");
                        int opt = sc.nextInt();
                        if (opt == 0){
                            System.out.println("Thank You!");
                            break;
                        }
                        else if (opt == 1){
                            System.out.println("\nThe amount available in your account = " + process.balance());
                        } else if (opt == 2){
                            System.out.println("Enter the amount you want to Deposit : ");
                        deposit = sc.nextInt();
                        process.deposit(deposit);
                        } else if (opt == 3){
                            System.out.println("Enter the amount you want to Withdraw : ");
                        withdraw = sc.nextInt();
                        process.withdraw(withdraw);
                        }
                    } while (true);
                } else {
                    System.out.println("Wrong ID or Password!\nTry again.");
                    break;
                }
                break;
            }
            //Wrong Input
            default : {
                System.out.println("Wrong Input.\nTry again later.");
                return;
            }
        }
    }  
}  