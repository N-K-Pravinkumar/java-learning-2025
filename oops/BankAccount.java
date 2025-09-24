/*Bank Account Simulation
    Concepts: Encapsulation, Method Overloading (simulated), Private Variables
    Problem:
    Create a class BankAccount with private attributes: accountNumber, balance.
            Methods: deposit(), withdraw(), get_balance().
    Use encapsulation to restrict direct access to the balance.*/
    public class BankAccount {
        private int accountNumber;
        private int balance;
        public  void deposit(int amount){
            if(amount>0){
                balance+=amount;
                System.out.println(amount+" was successfully Deposited...");
            }else{
                System.out.println("Inv aild amount");
            }
        }
        public void withdraw(int amount){
            if(amount>0){
                balance-=amount;
                System.out.println(amount+" was successfully withdraw...");
            }else{
                System.out.println("Invaild amount");
            }
        }
        public void get_Balance(){
            System.out.println("Account balance : "+balance);
        }

}
