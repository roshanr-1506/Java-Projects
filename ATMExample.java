//import required class and pacakges
import java.util.Scanner;
//create ATMExample class to implement the ATM functionality
public class ATMExample {
//main method starts
	public static void main (String [] args) {
//deeclare and intialize balance 
		int balance = 100000 , withdraw , deposit;
//create a scanner class object to get choice of user
		Scanner sc = new Scanner(System.in);
	while(true)
	{
	System.out.println("Automated Teller Machine");
	System.out.println("Choose 1 for Withdraw");
	System.out.println("Choose 2 for deposit");
	System.out.println("Choose 3 for check balance");
	System.out.println("Choose 4 for EXIT");
	System.out.println("Choose the operation you want to perform");
//get choice from user
	int choice = sc.nextInt();
	switch(choice)
	{
	case 1:
		System.out.println("Enter money to be withdrawn");
//get the withdrawn money from user
		withdraw = sc.nextInt();
//check wether the balance is greater than or equal to the withdrawal amount
		if(balance >+ withdraw)
		{
//remove the withdrawl amount from the total balance
			balance = balance - withdraw;
			System.out.println("Please colect your money");
		}
		else
		{
		//show costom error message
			System.out.println("Insufficient Balance");
		}
		System.out.println("");
		break;
	case 2:
		System.out.println("Enter money to be deposited");
//get deposited amount from the user
		deposit = sc.nextInt();
//add the deposit aount to the total balance
		balance = balance + deposit;
		System.out.println("Your money has been successfully deposited");
		System.out.println("");
		break;
	case 3:
//display the total balance of the user
		System.out.println("Balance: "+balance);
		System.out.println("");
		break;
	case 4:
//exit from the menue
		System.exit(0);
	}
	}
	}

}
