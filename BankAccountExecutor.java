class BankAccountExecutor{
public static void main(String[] args){
	BankAccount.getBalance();
System.out.println("the bank balance is:");
BankAccount.credit(1000.00);
double availablebalance=BankAccount.getBalance();
System.out.println("the credit amount"+availablebalance);
BankAccount.credit(600.00);
 availablebalance=BankAccount.getBalance();
System.out.println("the credit amount"+availablebalance);

BankAccount.debit(1000.00);
availablebalance=BankAccount.getBalance();
System.out.println("the credit amount"+availablebalance);

}
}




