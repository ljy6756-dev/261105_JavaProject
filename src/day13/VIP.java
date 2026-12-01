package day13;

public class VIP extends Customer {
	//- VIP : 제품 구매시 할인 10% / 구매금액의 5% 적립
	// - VIP : 전담 상담사 멤버변수 추가 (agentNum, agentName, saleRatio)
	
	//멤버변수
	protected String agentName;
	protected String agentNum;
	protected double saleRatio;
	
	public VIP() {}

	public VIP(int customerID, String customerName, String agentName, String agentNum) {
		super(customerID, customerName);
		this.agentName = agentName;
		this.agentNum = agentNum;
		customerGrade = "VIP";
		bonusPoint = (int) 0.1;
		bonusRatio = (int) 0.05;
	}
	
	@Override
	public int calcprice(int price) {
		// TODO Auto-generated method stub
		super.calcprice(price);
		return price - (int)(price* saleRatio);
	}

	public void printInfo() {
		System.out.println(customerName+"님은 "+customerGrade+"등급이며, 적립포인트는"+bonusPoint+"점 입니다.");
		System.out.println("VIP등급 문의사항은 "+ "상담사명: "+agentName+" 번호: "+agentNum+"로 문의 바랍니다.");
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getAgentNum() {
		return agentNum;
	}

	public void setAgentNum(String agentNum) {
		this.agentNum = agentNum;
	}

	public double getSaleRatio() {
		return saleRatio;
	}

	public void setSaleRatio(double saleRatio) {
		this.saleRatio = saleRatio;
	}

	@Override
	public String toString() {
		return "VIP [agentName=" + agentName + ", agentNum=" + agentNum + ", saleRatio=" + saleRatio + ", customerID="
				+ customerID + ", customerName=" + customerName + ", customerGrade=" + customerGrade + ", bonusPoint="
				+ bonusPoint + ", bonusRatio=" + bonusRatio + "]";
	}
	
	
	
	
}