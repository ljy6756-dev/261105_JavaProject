package bank;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;


public class Bank {

	
	private String bankName;
	
	private List<Customer> list = new ArrayList<>();
	
	public void print(Scanner scan) throws IOException {
	BufferedWriter bw = new BufferedWriter(new FileWriter("bankList.txt"));
	StringBuffer sb = new StringBuffer();
	sb.append(false);
	
	for(Customer c : list) {
		sb.append(c);
		sb.append("\n");
		
	}
	bw.write(sb.toString());
	System.out.println("입력완료");
	bw.close();
	}
	
	public Bank()	{}
	
	public Bank(String bankName)	{
		this.bankName = bankName;
	}
	
	public void addCostomer(String bankName, String name, String account, int balance)	{
		Customer c = new Customer(bankName, name, account, balance);
		
		list.add(c);
		System.out.println(c);
	}
	public Customer findCustomer(String account) {
		for(Customer c : list) {
//			System.out.println(c.getAccount());
//			System.out.println(account);
//			System.out.println(c.getAccount().equals(account));
			if(c.getAccount().equals(account)) {
				return c;
			}
			
		}
		return null;
		
	}

	@Override
	public String toString() {
		return "Bank [bankName=" + bankName + ", list=" + list + "]";
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public List<Customer> getList() {
		return list;
	}

	public void setList(List<Customer> list) {
		this.list = list;
	}

	@Override
	public int hashCode() {
		return Objects.hash(bankName, list);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Bank other = (Bank) obj;
		return Objects.equals(bankName, other.bankName) && Objects.equals(list, other.list);
	}
	
}
