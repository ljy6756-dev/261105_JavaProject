package day15;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ListEx02 {


	public static void main(String[] args) {
		/* 숫자를 입력받아 리스트로 출력
		 * 출력 => 전체 합계 출력
		 * 입력형식 String => String[] => list<Integer>
		 * 47,85,96,45,69,85,63,26,15 enter
		 */ 
		
//		System.out.print("입력숫자: ");
//        String str = "47,85,96,45,69,85,63,26,15";
//
//        String[] arr = str.split(",");
//		List<Integer> list = new ArrayList<>();
//
//		for(int i = 0; i<arr.length; i++) {
//			System.out.print(arr[i]+" ");
//			
//			int num = Integer.parseInt(arr[i]);
//			list.add(num);
//		}System.out.println();
//		System.out.println("숫자 리스트 : " + list);
//
//        int sum = 0;
//
//        for(int num : list) {
//            sum += num;
//        }
//        System.out.println("전체 합계 : " + sum);

//		Scanner scan = new Scanner(System.in);
//		System.out.println("점수를 입력(,로 구분) >");
//		String number = scan.next();
//		
//		String[] num = number.split(",");
//		System.out.println(Arrays.toString(num));
//		
//		int sum = 0;
//		List<Integer> list = new ArrayList<>();
//		
//		for(String n : num) {
//			int  score = Integer.parseInt(n);
//			list.add(score);
//			sum += score;
//		}
//		
//		System.out.println(list);
//		System.out.println(sum);
//		
		
        Scanner sc = new Scanner(System.in);


        System.out.println("숫자를 입력하세요.");
        String str = sc.nextLine();

        String[] arr = str.split(",");

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < arr.length; i++) {

            int num = Integer.parseInt(arr[i]);

            list.add(num);
        }

        System.out.println("입력한 숫자 : " + list);

        int sum = 0;
        
        for(int num : list) {
            sum += num;
        }
        System.out.println("전체 합계 : " + sum);

        sc.close();
		
	}

}
