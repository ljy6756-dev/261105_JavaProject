package day19;

import java.util.ArrayList;
import java.util.List;

public class EnumCoffeeMain {

	public static void main(String[] args) {
		// 커피 메뉴(가격)을 enum 클래스 완성
		// 주문 클래스 커피에 대한 메뉴, 수량, 가격 => 출력(Order class)
		
		List<Order> orderList = new ArrayList<>();
		orderList.add(new Order(Coffee.AMERICANO, 5));
		orderList.stream().forEach(System.out::println);      
		
//		Coffee c = new Coffee("아메리카노", Coffee.AMERICANO, 2000);

		
		// 메뉴 추가 => 출력
		// 총금액 출력
	}

}

class Order {
	private Coffee coffee;
	private int cnt;
	private int total;
	
	public Order(Coffee coffee, int cnt) {
		this.coffee = coffee;
		this.cnt = cnt;
		this.total = total;
	}


	public Coffee getCoffee() {
		return coffee;
	}

	public void setCoffee(Coffee coffee) {
		this.coffee = coffee;
	}

	public int getCnt() {
		return cnt;
	}

	public void setCnt(int cnt) {
		this.cnt = cnt;
	}

	public int getTotal() {
		return coffee.getP() * cnt;
	}

	public void setTotal(int total) {
		this.total = total;
	}


	@Override
	public String toString() {
		return "Order [coffee=" + coffee + ", cnt=" + cnt +"total => "+getTotal()+"원]";
	}





	
	
	
	
	
}
