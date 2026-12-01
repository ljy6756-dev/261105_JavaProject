package day15;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Map02 {

	public static void main(String[] args) {
		// 과목 / 점수 를 저장하는 map을 생성
		// 과목, 점수 => 입력 받아 map 추가
		// 종료 키워드가 나올 때까지 반복 (1=계속, 0=종료)
		// 출력, 합계, 평균 출력
		Scanner scan = new Scanner(System.in);

		Map<String, Integer> map = new HashMap<>();

		int cho = 1;

		while (cho != 1) {
			// 과목, 점수
			System.out.println("과목을 입력하세요>");
			String subject = scan.next();

			System.out.println("점수를 입력하세요>");
			int score = scan.nextInt();
			// map추가
			map.put(subject, score);
			System.out.println("계속입력=1 / 종료=0");
			cho = scan.nextInt();

		}//종료
		if (cho == 0) {
			System.out.println("종료");
		}else {System.out.println("다시입력해주세요");
		cho = scan.nextInt();
		
		}
		
		System.out.println("과목 및 점수 : " + map);

		int sum = 0;
		for (int score : map.values()) {
			sum += score;
		}

		double avg = 0;

		if (map.size() > 0) {
			avg = (double) sum / map.size();

		}
		System.out.println("합계: " + sum + "점");
		System.out.println("평균: " + avg + "점");

		scan.close();

	}

}
