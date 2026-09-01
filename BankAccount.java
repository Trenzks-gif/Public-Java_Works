
public class BankAccount {

	private String accountNumber;
	private String ownerName;
	private double balance;
	private boolean isFrozen;

	public BankAccount() {
		accountNumber = "accountNum";
		ownerName = "accountName";
		balance = 0.0;
		isFrozen = false;
	}
	
	public BankAccount(String accountNumbers, String ownerName, double balances, boolean isFrozen) {
		this.accountNumber = accountNumbers;
		this.ownerName = ownerName;
		this.balance = balances;
		this.isFrozen = isFrozen;
		
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public String getOwnerName() {
		return ownerName;
	}
	public double getBalances() {
		return balance;
	}
	public boolean getIsFrozen() {
		return isFrozen;
	}
	public void setAccountNumber(String accountNum) {
		this.accountNumber = accountNum;
	}
	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}
	public void setBalance(double balances) {
		if (balances >= 0) {
		this.balance = balances;
	}
		else if (balances <= 0) {
			System.out.println("System error");
		}
	}
		public void withdraw(double amountWithdrawn) {
			if (isFrozen == false && amountWithdrawn <= balance) {
				balance -= amountWithdrawn;
				System.out.println("+=============================================+");
				System.out.println("Account Name: " + ownerName);
				System.out.println("Account Number: " + accountNumber);
				System.out.println("Owner Balance: " + balance);
				System.out.println("Is the Account Frozen = " + isFrozen);
				System.out.println("Withdrawal Successful");
				System.out.println("+=============================================+");
			}
			else if (isFrozen == true && amountWithdrawn <= balance){
				System.out.println("+=============================================+");
				System.out.println("Account Name: " + ownerName);
				System.out.println("Account Number:" + accountNumber);
				System.out.println("Is the Account Frozen = " + isFrozen);
				System.out.println("Withdrawal Failure | Frozen Account");
				System.out.println("+=============================================+");
			}
			else {
				System.out.println("+=============================================+");
				System.out.println("Account Name: " + ownerName);
				System.out.println("Account Number:" + accountNumber);
				System.out.println("Is the Account Frozen = " + isFrozen);
				System.out.println("Withdrawal Failure | Low Funds");
				System.out.println("+=============================================+");
			}
		}
			public void interest(int monthlyInterest) {
			for (int month = 1; month <= monthlyInterest; month++) {
	
			double lastMonthBalance = balance;
			balance *= 1.01;
			int lastMonth = (int)(lastMonthBalance / 100);
			int newMonth = (int)(balance / 100);
			int newAmount = (int)(newMonth - lastMonth);
	
			for (int monthly = 1; monthly <= newAmount; monthly++) {

				System.out.print("*");
			}
			}
			}
			 
	public void setIsFrozen(boolean frozen) {
		this.isFrozen = frozen;
	}

}
			
	
	


