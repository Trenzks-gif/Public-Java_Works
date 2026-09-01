
public class BankAccountTest {

	public static void main(String[] args) 
	{
int limiter = 0;
		BankAccount[] newAccount = {
				new BankAccount (" 02913 ", " Gordon Freeman ", 369.11, false),
				new BankAccount (),
				new BankAccount (" 12341 ", " Markie Pliers ", 400.00, true),
				new BankAccount ()
		};
		System.out.println("+=============================================+");
		System.out.println("+=========== Bank Account System =============+");
		System.out.println("+=============================================+");
		System.out.println("+========== Withdrawal Status ================+");
		System.out.println("+=============================================+");
do {
	newAccount[0].withdraw(20);	
limiter++; 
  
	if (limiter >= 40 || newAccount[0].getBalances() <= 30) {
	    break;
	}




}while (newAccount[0].getBalances() >= 30);
if (newAccount[2].getIsFrozen() == false ) {
	newAccount[0].setBalance(newAccount[0].getBalances() + 10);
	newAccount[0].withdraw(50);
	{
		
	}

	
}
else {
	System.out.println("+=============================================+");
	System.out.println("Transfering Balance to " + newAccount[2].getOwnerName() + " From " + newAccount[0].getOwnerName());
	System.out.println("Transfer Failed | " + "Frozen Account:"+ newAccount[2].getOwnerName());
}
System.out.println("+=============================================+");
System.out.print("Balance crosses $100 threshold : ");
System.out.println("+=============================================+");

	newAccount[2].interest(70);

for (int newLoop = 0; newLoop < 4; newLoop++) {
	System.out.println();
	System.out.println("Owner Name: " + newAccount[newLoop].getOwnerName() + "\nRemaining Balance: " + newAccount[newLoop].getBalances());
}


}
}