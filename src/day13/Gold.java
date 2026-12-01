package day13;

public class Gold extends Customer {

	//Gold : 제품 구매시 할인 5% / 구매금액의 3% 적립
	
	private double saleRatio;
	
	public Gold() {}
	
	public Gold(int customerID, String customerName) {
		super(customerID, customerName);
		super.customerGrade = "Gold";
		this.bonusPoint = (int) 0.03;
		super.bonusRatio = 0.05;
	}
	@Override
	public int calcprice(int price) {
		// 부모 메서드 오버라이딩
		// 금액을 그대로 리턴
	super.calcprice(price);
	return price - (int)(price* saleRatio);
	}


	public double getSaleRatio() {
		return saleRatio;
	}

	public void setSaleRatio(double saleRatio) {
		this.saleRatio = saleRatio;
	}

	@Override
	public String toString() {
		return "Gold [customerID=" + customerID + ", customerName=" + customerName + ", customerGrade=" + customerGrade
				+ ", bonusPoint=" + bonusPoint + ", bonusRatio=" + bonusRatio + "]";
	}

	
	
	
}
