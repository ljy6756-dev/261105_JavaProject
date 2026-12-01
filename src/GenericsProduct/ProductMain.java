package GenericsProduct;

import java.util.Scanner;

public class ProductMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		
		ProductController c = new ProductController();
		
		while(true) {
			System.out.println("------★★분식집------");
			System.out.println("1.메뉴보기 | 2.제품주문 | 3.주문내역보기 | 4. 메뉴추가 | 5. 메뉴삭제 | 6. 메뉴수정 | 7.종료");
		    System.out.print("번호선택>");
			int menu = scan.nextInt();
			
			if(menu == 7) {
				System.out.println("주문을 종료합니다");
				c.printOrder();
				break;
			}else{
				if(menu <0 || menu >7) {
					System.out.println("다시 입력해주세요");
					continue;
				}
			}
			switch(menu) {
			
			case 1: c.printMenu(scan); break;
			case 2: c.addOrder(scan); break;
			case 3: c.printOrder(); break;
			case 4: c.addMenu(scan); break;
			case 5: c.deleteMenu(scan); break;
			case 6: c.updateMenu(scan); break;
			case 7: c.printOrder(); break;
			default: throw new RuntimeException();
			
			
			}
			}
		
		scan.close();

		
		
	}


}
