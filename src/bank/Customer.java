package bank;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Objects;

public class Customer {
	//은행이름, 이름, 은행명, 잔액
	private String bankName;
	private String name;
	private String account;
	private int balance;
	private String action;
	
	public Customer()	{}
	
	public Customer(String bankName, String name, String account, int balance) {
		this.bankName = bankName;
		this.name = name;
		this.account = account;
		this.balance = balance;
		
		loadBanance();
	}
	//입금
	public void deposit(int money) {
		if(money <=0) {
		System.out.println("잘못된 금액입니다");
		return;
		}
		
		balance += money;
		
		System.out.println("입금: "+money);
		
		SaveAccount("입금", money);
		PrintAction("입금", money);
		return;
	}
	//출금
	public void Withdrawal(int money) {
		if(money <=0 || balance < money) {
			System.out.println("출금할 수 없습니다");
			return;
		}
		balance -= money;
		
		SaveAccount("출금", money);
		PrintAction("출금", money);
		return;
	}
	
	public void transfer(Customer target, int money)	{
		if(target == null || target == this || money <= 0 || balance < money) {
		            System.out.println("송금할 수 없습니다.");
		      return;
		    }
	}
	
	private void PrintAction(String string, int money) {
		// TODO Auto-generated method stub

    }
		
	

	private void SaveAccount(String string, int money) {
		// TODO Auto-generated method stub
		 try {
	            FileWriter fw = new FileWriter("account_" + bankName + "_" + account + ".txt", true);

	            fw.write(action + "|" + money + "|" + balance + "\n");

	            fw.close();

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    // FileReader : 통장 기록 읽기
		

	private void loadBanance() {
		// TODO Auto-generated method stub
		
	}
	
	public void ptintAccount(String string, int money) {
		// TODO Auto-generated method stub

        System.out.println("====================");
        System.out.println("은행 : " + bankName);
        System.out.println("이름 : " + name);
        System.out.println("계좌 : " + account);
        System.out.println("거래 : " + action);
        System.out.println("금액 : " + money);
        System.out.println("잔액 : " + balance);
        System.out.println("====================");
		
	}

	
	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}

	@Override
	public String toString() {
		return "Customer [은행명=" + bankName + ", 고객명=" + name + ", 계좌번호=" + account + ", 잔액=" + balance
				+ "]";
	}


	@Override
	public int hashCode() {
		return Objects.hash(account, Integer.valueOf(balance), bankName, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Customer other = (Customer) obj;
		return Objects.equals(account, other.account) && balance == other.balance
				&& Objects.equals(bankName, other.bankName) && Objects.equals(name, other.name);
	}

	
	
}
