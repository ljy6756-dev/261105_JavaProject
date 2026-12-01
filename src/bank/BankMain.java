package bank;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankMain extends Bank {

	@SuppressWarnings("resource")
	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
	
		Bank woori = new Bank("우리은행");
		Bank shinhan = new Bank("신한은행");
		
		
		woori.addCostomer("우리은행","홍길동", "1001", 100000);
		woori.addCostomer("우리은행","이순신", "1002", 200000);
		woori.addCostomer("우리은행","김미선", "1003", 100000);
		
		shinhan.addCostomer("신한은행","홍길동", "2001", 500000);
		shinhan.addCostomer("신한은행","이순신", "3001", 400000);
		shinhan.addCostomer("신한은행","짱구", "4001", 900000);
		
		List<Bank> bankList = new ArrayList<>();
		
		bankList.add(woori);
		bankList.add(shinhan);
//		System.out.println("--우리은행고객리스트--");
//		System.out.println(bankList.get(0).getList());
//		
//		System.out.println("--신한은행고객리스트--");
//		System.out.println(bankList.get(1).getList());
		Customer myAccount = selectAccount(scan, bankList) ;

		while(true) {
			
			System.out.println("------ATM------");
			System.out.println("1. 입금(내계좌입금)");
			System.out.println("2. 출금(내계좌출금)");
			System.out.println("3. 송금(타계좌송금)");
			System.out.println("4. 내 계좌보기");
			System.out.println("5. 종료");
			
			System.out.println("메뉴선택>");
			int menu = scan.nextInt();
			if(menu ==5) {
				break;
			}
	
			switch(menu) {
			case 0: myAccount = selectAccount(scan, bankList);
				break;
				
			case 1: myAccount = selectAccount(scan, bankList);
				if(myAccount == null) {
					System.out.println("계좌를 설정하세요");
					continue;
				}
				System.out.println("입금금액 >");
				int deposit = scan.nextInt();
				
				myAccount.deposit(deposit);


				
			case 2: 
				if(myAccount == null) {
					System.out.println("계좌를 설정하세요");
					continue;
				}
				System.out.println("출금금액>");
				int withdrawal = scan.nextInt();
				
				myAccount.Withdrawal(withdrawal);
				
				break;
			case 3: 
				if(myAccount == null) {
					System.out.println("계좌를 설정하세요");
					continue;
				}
				System.out.println("송금할 계좌를 선택하세요>");
				
				Customer target = selectAccount(scan, bankList);
				
				if(target ==null) {
					System.out.println("계좌가 없습니다");
					break;
				}
				System.out.println("송금금액>");
				int money = scan.nextInt();
				
				myAccount.transfer(target, money);
				break;
				
			case 4: 
				if(myAccount == null) {
					System.out.println("계좌를 설정하세요.");
					continue;
				}

				
			case 5: System.out.println("ATM을 종료합니다.");
				break;
				
			default: System.out.println("없는 메뉴입니다. 다시선택해주세요."); 
			
			if(menu == 5) {
			    break;
			}

			}

		}			
		scan.close();

	}

	public static Customer selectAccount(Scanner scan, List<Bank> bankList) {
		// TODO Auto-generated method stub
		
		System.out.println("\n------계좌설정------");
		
		for(int i = 0; i < bankList.size(); i++) {
			System.out.println((i+1) + ". "+ bankList.get(i).getBankName());
			
		}
		System.out.println("은행선택>");
		int select = scan.nextInt();
		
		
		if(select < 1 || select > bankList.size()) {
			System.out.println("잘못된 은행입니다.");
	    return null;
		}
		
		Bank bank = bankList.get(select-1);
		System.out.println(bank);
		
		System.out.println("계좌번호>");
		String account = scan.next();
		
		Customer c = bank.findCustomer(account);
//		System.out.println(c);
//		for(int i = 0; i < bankList.size(); i++) {
//			
//		}
//		c.getAccount()
		if(c == null) {
		    System.out.println("없는 계좌입니다.");
		    return null;
		}

		System.out.println("계좌설정완료");
		System.out.println("이름: " + c.getName());
		System.out.println("은행명: " + bank.getBankName());
		System.out.println("잔액: " + c.getBalance());

		return c;

	}
	
}
