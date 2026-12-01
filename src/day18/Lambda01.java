package day18;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class Lambda01 {

	public static void main(String[] args) {
		// 람다식 : 이름이 없는 익명 함수를 간결하게 표현하는 문법 (jdk 8 도입)
		// 기본 문법 (매개변수) -> {구현 또는 반환값}
		// 매개변수의 타입 생략, 리턴 타입 직접 적어주진 않음.
		// 매개변수의 타입을 컴파일러가 문맥을 통해 추론
		// 매개변수가 1개면 () 생략가능
		// 실행문도 1줄이면 {} 생략가능 (return도 생략가능)
		// a -> a+1;
		
		// lambda : 외부 자료의 부수적인 영향을 주지 않도록 구현된 방식
		// stream : 자료의 대상과 상관없이 동일한 연산을 수행할 수 있도록 구성해주는 반복자
		// - 앞의 메서드 연산의 리턴 값이 다음 메서드의 매개변수가 되는 형태
		// - 메서드 체이닝 기법
		
		/* (a,b) -> {return a+b;}
		 * (a) -> {return a+1;}
		 * a -> {return a+1;}
		 * - 실행문이 1줄이면 return 생략가능
		 * a -> return a+1;  => 오류
		 * a -> a+1;
		 * (a,b) -> a+b;
		 * */
		
		String email = "abcd@naver.com";
		String result = email.substring(0, 5).concat("1111");  
		//concat: 문자열, 배열, 셀 범위 등 둘 이상의 데이터를 순서대로 이어 붙여 하나로 합치는 기능 또는 함수
		System.out.println(result);
		
		List<Integer> list = new ArrayList<>();
		list.add(5);
		list.add(3);
		list.add(9);
		list.add(1);
		list.add(6);
		
		System.out.println(list);
		System.out.println("-----향상된 for문-----");
		for(int i : list) {    //향상된 for문
			System.out.print(i+" ");
		}
		
		// forEach : 배열이나 컬렉션의 각 요소를 처음부터 끝까지 순회하며 작업을 수행하는 반복문 또는 메서드
		System.out.println();
		System.out.println("--forEach--");
		list.forEach(n -> System.out.print(n+" "));
		
		// Consumer : 메서드 값을 구현하고 출력
		System.out.println("--Consumer--");
		Consumer<Integer> method01 = (n) -> {
			System.out.print(n+" ");
		};
		System.out.println();
		System.out.println("Consumer 를 구현한 출력");
		list.forEach(method01);
		
		// Consumer : lambda에서 사용되는 함수형 인터페이스
		// BiConsumer : item 2개를 받아서 처리
		// Function .... 
		// 굳이 구현해서 쓰지 않음. (번거로움)
		
		System.out.println();
		System.out.println("---map---");
		Map<String, Integer> map = new HashMap<>();  // k: String    , v: Integer
		map.put("hong", 78);
		map.put("kim", 98);
		map.put("lee", 52);
		map.put("pack", 63);
		map.put("choi", 58);
		
		for(String key : map.keySet()) {  //향상 : 키값에서 셋된 키를 끝날때 까지 돌린다
			System.out.println(key+":"+map.get(key));
		}
		
		System.out.println("--forEach--");
		map.forEach((k,v)-> {System.out.println(k+":"+v);});
		
		
		// 함수형 인터페이스 구현
		Number sum = (a,b) -> {
			return a+b;
		};
		
		int s = sum.add(100, 200);
		System.out.println(s);

	}

}


// 람다용 함수형 인터페이스 생성 => @FunctionalInterface
@FunctionalInterface
interface Number{
	// 메서드는 1개
	int add(int a, int b);
	
	//int max(int a, int b);
}