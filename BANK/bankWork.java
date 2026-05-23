package BANK;
public class bankWork {
//Information Variables
    private int balance;
    private int id;
    private int password;
//Getters & Setters
    //Balance
    public void setBalance(int balance){
        this.balance = balance;
    }
    public int getBalance(){
        return balance;
    }
    //ID
    public void setId(int id){
        this.id = id;
    }
    public int getId(){
        return id;
    }
    //Password
    public void setPassword(int password){
        this.password = password;
    }
    public int getPassword(){
        return password;
    }
//Method to check ID & Password
    public boolean accountIdCheck(int id){
        return this.id == id;
    }
    public boolean accountPasswordCheck(int password){
        return this.password == password;
    }
//Deposit Method
    public void deposit(int amount){
        if(amount <= 0)
            System.out.println("The amount must be above 0.\n");
        else{
            balance += amount;
            System.out.println("\n" + amount + " has been successfully deposited!\n");
        }
    }
//Withdrawal Method
    public void withdraw(int amount){
        if(amount > balance)
            System.out.println("You don't have enough balance left.\n");
        else if(amount <= 0)
            System.out.println("You can only withdraw more than 0.\n");
        else{
            balance -= amount;
            System.out.println("\n" + amount + " has been successfully withdrawn!\n");
        }
    }
//Balance Checking Method
    public int balance(){
        return balance;
    }
//ID & Password Checker
    public boolean idCheck(int id){
        return this.id == id;
    }
    public boolean passwordCheck(int password){
        return this.password == password;
    }
}