package day13;

public class CustomerMain extends VIP {

	public static void main(String[] args) {
		// 백화점 고객 등륵
		/* - 일반고객(적립) / gold고객(할인+적립) / VIP고객(할인+적립)
		 * 
		 * 고갹 => Customer(부모클래스)
		 * - 멤버변수 : 고객ID, 고객명, 등륵, 포인트(적립), 적립비율
		 * 
		 * - 일반 고객(기본등급) : silver
		 * - 기본 적립 비율 : 구매 금액의 1% 적립
		 * 
		 * - 등급체계 
		 * Silver / Gold / VIP
		 * - Silver : 제품 구매시 할인 0% / 구매금액의 1% 적립
		 * - Gold : 제품 구매시 할인 5% / 구매금액의 3% 적립
		 * - VIP : 제품 구매시 할인 10% / 구매금액의 5% 적립
		 * - VIP : 전담 상담사 멤버변수 추가 (agentNum, agentName)
		 * 
		 * 1. 포인트 적립계산 메서드
		 *  - 구매 금액을 기준으로 포인트 계산 => 포인트 누적 적립
		 *  - 할인 여부도 체크하여 구매 금액을 리턴
		 *  
		 * 2. 출력 메서드
		 * - 홍길동 님은 Gold 고객이며, 현재 포인트는 5000점 입니다.
		 * - 짱구님은 VIP 고객이며, 현재 포인트는 5000점 입니다.
		 *   전담 상담사는 짱아이고, 번호는 1111입니다. <- VIP만 추가
		 * 
		 */
		Customer c = new Customer();
		
		Customer[] customers = new Customer[10];
		customers[0] = c;
		customers[1] = new Customer(222, "최순자");
		customers[2] = new VIP(111, "이순신", "짱구", "1588-3366");
		customers[3] = new Customer(333, "김유신");
		customers[4] = new Customer(444, "정약용");
		customers[5] = new Customer(555, "세종");
		customers[6] = new VIP(666, "최군", "짱구", "1588-3366");
		customers[7] = new Customer(777, "최영");
		customers[8] = new Gold(888, "김좌진");
		customers[9] = new Gold(999, "박영규");
		

		
		System.out.println("-- 지불금액과 포인트 금액 계산 --");
		int price1 = 100000;
		for(int i=0; i<customers.length; i++) {
			int salePrice = customers[i].calcprice(price1);
			System.out.println("지불금액 : "+ salePrice);
			customers[i].printInfo();
			System.out.println();
		}
		 price1 = 50000;
		for(int i=0; i<customers.length; i++) {
			int salePrice = customers[i].calcprice(price1);
			System.out.println("지불금액 : "+salePrice);
			customers[i].printInfo();
			System.out.println();
		}
		
		//다운케스팅
		//상담사 짱아(1) => 철이(3)
		
		for(int i =0; i<customers.length; i++) {
			if(customers[i] instanceof VIP) {
				VIP vip = (VIP)customers[i];
				if(vip.getAgentName().equals("짱구")) {
					vip.setAgentName("철이");
					vip.setAgentNum("3");
				}
			}
		}
System.out.println("----vip 리스트----");
		
		//vip 고객 리스트 출력
		for(int i=0; i<customers.length; i++) {
			if(customers[i] instanceof VIP) {
				customers[i].printInfo();
			}
		}
		
	
		
		
		

	}

}
