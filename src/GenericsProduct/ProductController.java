package GenericsProduct;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class ProductController {  //interface 필수아님
	
	private Scanner scan;
	// 메뉴저장리스트
	private List<Product<String, Integer>> menu = new ArrayList<>(); 
	
	//주문저장리스트
	private List<Order<String, Integer>> order = new ArrayList<>(); 
	
	//메뉴작성
	public ProductController() {

		menu.add(new Product<>("김밥", 3000));
		menu.add(new Product<>("라면", 4000));
		menu.add(new Product<>("떡볶이", 4500)); 
		menu.add(new Product<>("튀김", 3500));
		menu.add(new Product<>("돈까스", 9000));
		menu.add(new Product<>("음료", 1000));
		
	}
	//추가 메뉴
	public void addMenu(Scanner scan) {
			System.out.println("메뉴명>");
			String name = scan.next();
			
			System.out.println("금액>");
			int price = scan.nextInt();
			
			menu.add(new Product<>(name,price));
			
			System.out.println("메뉴추가완료");
			
		}
	
	//메뉴 출력
	public void printMenu(Scanner scan) {
		
		System.out.println("-----메뉴판-----");
		for(int i=0; i<menu.size(); i++) {
			System.out.println((i+1)+". "+ menu.get(i));
		}
	}
		
	//메뉴 주문
	
	public void addOrder(Scanner scan) {
		while(true) {
		printMenu(scan);

		System.out.println("주문번호>(7번 돌아가기) ");
		int num = scan.nextInt();
		
		if(num < 1 || num > menu.size()) {
			System.out.println("메뉴로 돌아갑니다.");
			return;
	}
		Product<String, Integer> p = menu.get(num - 1);
	
	System.out.println("주문수량>");
	int count = scan.nextInt();
	scan.nextLine();
	
	if(count <=0) {
		System.out.println("수량을 확인해 주세요");	
		return;
	}
	//주문
	Order<String, Integer> o = new Order<>(p.getMenu(), p.getPrice(), count);

	order.add(o);
	
	System.out.println("주문완료!!");
	
	}
	}
	public void printOrder()	{
		
		if(order.size() == 0) {
			System.out.println("주문내역이 없습니다.");
			return;
		}
		int sum =0;
		System.out.println("============영수증============");
		System.out.println("메뉴명\t가격\t수량\t금액");
		
		for(int i = 0; i < order.size(); i++) {
			Order<String, Integer> o = order.get(i);
			
			o.print();
			sum += o.getTotal();
		}
		System.out.println("============================");
		System.out.println("총금액: "+sum+"원");
		
	}
	
	//메뉴 수정
	public void updateMenu(Scanner scan) {
		
		printMenu(scan);
		
		System.out.println("메뉴 수정번호>");
		int num = scan.nextInt();
		scan.nextLine();
		
		if(num < 1 || num > menu.size()) {
			System.out.println("잘못된 번호입니다");
			return;
		}
		
	Product<String, Integer> p = menu.get(num-1);

	System.out.println("수정메뉴명>");
	String name = scan.nextLine();
	System.out.println("수정가격금액>");
	int price = scan.nextInt();
	
	p.setMenu(name);
	p.setPrice(price);
	
	System.out.println("메뉴수정완료");
	
	}
	
public void deleteMenu(Scanner scan) {
		
	printMenu(scan);
	
	System.out.println("삭제메뉴번호>");
	int num = scan.nextInt();
	scan.nextLine();
	
	if(num < 1 || num > menu.size()) {
		System.out.println("잘못된 번호입니다");
		return;
	}
	menu.remove(num - 1);
	
	System.out.println("메뉴삭제완료");
	
}
}
	
	