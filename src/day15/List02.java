package day15;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class List02 {

	public static void main(String[] args) {
		// 리스트를 생성하여 과일 5가지 정도 저장하고 => 출력(향상된 for문 / Iterator)
		
		//1. 내 리스트에 '사과'가 있으면 '사과판매' / 없으면 '재고없음' 출력

		List<String> list = new ArrayList<>();
		
	    list.add("사과");
	    list.add("배");
	    list.add("포도");
	    list.add("오렌지");
	    list.add("딸기");
	    
	    System.out.println("---향상된 for문 출력---");
		for(String fluit : list) {
			System.out.println(list);
			break;
		}
		if(list.contains("사과")) {
			System.out.println("사과판매");
		}else {
			System.out.println("재고없음");
		}
		
		
		System.out.println("---Iterator 출력---");
		Iterator<String> fr = list.iterator();
		while(fr.hasNext()) {
			String frt = fr.next();
			if(list.contains("샤인머스캣")) {
				System.out.println("샤인머스캣판매");
			}else {
				System.out.println("재고없음");
				break;
			}
			String frt1 = list.contains("사과") ? "사과판매" : "재고없음";
			
//			if(list.indexOf("사과"))
		}
		
		
	}

}
