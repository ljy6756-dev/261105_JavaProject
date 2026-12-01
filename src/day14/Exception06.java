package day14;

import java.util.Arrays;

public class Exception06 {

	public static void main(String[] args)  {
		
		Exception06 e06 = new Exception06();
		
	   try {
		int arr[] = e06.ranArr(5, 100, 1);
		System.out.println(Arrays.toString(arr));
				
					
		} catch (Exception e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
		}
	   System.out.println("종료");
	}
	
	
	/* 배열의 길이(size)를 입력받아 해당 길이의 배열을 생성
	 * 랜덤(0~100)으로 값을 채워 리턴하는 메서드
	 * 
	 * - count가 0보다 작거나 같다면 예외발생
	 * (math.random()*count) + start
	 * - size가 0보다 작거나 같다면 예외 발생
	 * 
	 * 매개변수 : size, count, start
	 * 리턴타입 : 배열
	 */
	
	//랜덤배열 생성 메서드
	public int[] ranArr(int size, int count, int start) throws RuntimeException {
		//사이즈 예외
		if(size <=0) {
			throw new RuntimeException("배열의 길이가 0이하 입니다");
		} //Exception 내가 직접 만들 수 있음
	    //카운트 예외
		if(count <=0) {
			throw new RuntimeException("random의 범위가 0보다 작습니다");
		}
		
		//배열생성
		int arr[]= new int[size];
		
		for(int i=0; i<arr.length; i++) {
			arr[i] = (int)(Math.random()*count)+start;
		}
		
		return arr;
		
		
		
	}
	

}
