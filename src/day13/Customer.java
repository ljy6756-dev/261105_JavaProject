package day13;

public class Customer {
	// 멤버변수 : 고객ID, 고객명, 등륵, 포인트(적립), 적립비율
	protected int customerID;
	protected  String customerName;
	protected String customerGrade;
	protected int bonusPoint;
	protected double bonusRatio;
	
	//생성자
	public Customer() {}
	
	public Customer(int customerID, String customerName) {
		this.customerID = customerID;
		this.customerName = customerName;
		this.customerGrade = "Silver";
		this.bonusPoint = bonusPoint;
		this.bonusRatio = 0.01;
		
	}
	//Silver : 제품 구매시 할인 0% / 구매금액의 1% 적립
	//Gold : 제품 구매시 할인 5% / 구매금액의 3% 적립
	public int calcprice(int price) {
		this.bonusPoint += (int)(price * bonusRatio);
		return price;
	}
	 
	public void printInfo() {
		System.out.println(customerName+"님은 "+customerGrade+"등급이며, 현재 포인트는"+bonusPoint+"점 입니다.");
	}

	@Override
	public String toString() {
		return "Customer [customerID=" + customerID + ", customerName=" + customerName + ", customerGrade="
				+ customerGrade + ", bonusPoint=" + bonusPoint + ", bonusRatio=" + bonusRatio + "]";
	}

	//getter, setter
	public int getCustomerID() {
		return customerID;
	}

	public void setCustomerID(int customerID) {
		this.customerID = customerID;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerGrade() {
		return customerGrade;
	}

	public void setCustomerGrade(String customerGrade) {
		this.customerGrade = customerGrade;
	}

	public int getBonusPoint() {
		return bonusPoint;
	}

	public void setBonusPoint(int bonusPoint) {
		this.bonusPoint = bonusPoint;
	}

	public double getBonusRatio() {
		return bonusRatio;
	}

	public void setBonusRatio(double bonusRatio) {
		this.bonusRatio = bonusRatio;
	}



}
