package Cafe;

import java.util.Scanner;

public class CafeMain {

	public static void main(String[] args) {
		// Cafe main
		/*
		 * 프로그램 설계서 kiosk - 메뉴명, 가격, 옵션, 옵션가격, 수량 ------------------------------- 클래스 총
		 * 4개 -coffee (에스프레소) => 부모클래스 자식클래스 - 1. Americano => Coffee + 물(500) =>2500 -
		 * 2. Latte => Coffee + 우유(1000) => 3000 - 3. Mocha => Coffee + 초콜릿(1500) =>
		 * 4500
		 * 
		 * 주문을 받아 Coffee[] 주문 정보 저장 => 영수증
		 * 
		 * 1. 아메리카노(2000) 2. 라떼 + 우유 (3000) 3. 모카 + 초콜릿(3500) 0. 주문완료(영수증 출력)
		 * 
		 */

		Scanner scan = new Scanner(System.in);  // 주문 스캔

		int orderCount = 0;   // 주문 합산수 카운팅
		Coffee[] orders = new Coffee[100];  // 주문량


		while (true) {   // 주문 반복
		System.out.println("======JY Caffee======");
		System.out.println("1. 아메리카노: 2000원");
		System.out.println("2. 카페라떼: 3000원");
		System.out.println("3. 카페모카: 3500원");
		System.out.println("0. 주문종료 / 영수증 출력");
		System.out.println("=====================");
		System.out.print("메뉴선택>");

		int menu = scan.nextInt();

		if (menu == 0) {
			System.out.println("주문종료");
			break;
			}
		if(menu <1 || menu >3)	{
			System.out.println("잘못된 선택입니다. 다시입력해주세요");
			continue;
		}
        System.out.println("수량> ");
        int cnt = scan.nextInt();
		
		
		System.out.println("추가옵션을 선택하시겠습니까? (y/n) ");
//		char add = scan.next().charAt(0);
//		boolean addOption = (add == 'y') ? true : false;
		
		//equalsIgnoreCase() : 대소문자 구분x
		// equals() : 대소문자 구분
		boolean addOption = scan.next().equalsIgnoreCase("y");
		
		//선택한 옵션 menu, cnt, option 여부
		// 해당 값을 주고, Coffee 클래스를 리턴
		
		
		Coffee coffee = null;

			// 메뉴 선택
		switch (menu) {  //1:1 주문 케이스

		case 1:
		coffee = new Americano();
		break;

		case 2:
		coffee = new Latte();
		break;

		case 3:
		coffee = new Mocha();
		break;

	    default:
		System.out.println("잘못된 메뉴입니다.");
		continue;
			}
		
		//화살표 방식(많이 사용하는 추세 JDK8, 11은 사용못함, JDK 14이후부터 가능)
//		return switch(menu) {
//		case 1 -> new Americano(cnt, addOption);
//		case 2 -> new Latte(cnt, addOption);
//		case 3 -> new Mocha(cnt, addOption);
//		default -> null;
//		};
		
		
			// 수량 입력
			System.out.print("수량 입력 : ");
			int count = scan.nextInt();

			if (count <= 0) {
				System.out.println("수량을 다시 입력해주세요.");
				continue;
			}

			// 수량 저장
			coffee.setCount(count);

			// 배열에 주문정보 저장
			orders[orderCount] = coffee;
			orderCount++;

			System.out.println(coffee.getMenu() + " " 
			+ count + "개 주문 완료!");

			System.out.println();

		}
		// 영수증 출력
		System.out.println();
		System.out.println("========== 영수증 ==========");

		int total = 0;

		for (int i = 0; i < orderCount; i++) {

			System.out.print("메뉴명 : " + orders[i].getMenu());
			System.out.print(" / 옵션 : " + orders[i].getOption());
			System.out.print(" / 수량 : " + orders[i].getCount());
			System.out.print(" / 금액 : " + orders[i].getTotalPrice() + "원");

			total += orders[i].getTotalPrice();

			System.out.println();
		}

		System.out.println("총 결제금액 : " + total + "원");
		System.out.println("==========================");

		scan.close();

	}

}