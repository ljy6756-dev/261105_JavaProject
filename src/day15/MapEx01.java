package day15;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MapEx01 {

	public static void main(String[] args) {
		// map을 활용한 단어장 프로그램 작성
		// 단어 : 뜻 => hello : 안녕
		// 1. 단어 등록 / 2. 단어검색 / 3.단어수정 / 4. 전체단어출력 / 5. 단어삭제 / 6. 종료
		// try / catch 활용
		Scanner scan = new Scanner(System.in); 

		Map<String, String> map = new HashMap<>();

		int menu = 0;

		while (menu != 6) {
			System.out.println("----영어단어장----");
			System.out.println("1. 단어 등록 / 2. 단어검색 / 3.단어수정 / 4. 전체단어출력 / 5. 단어삭제 / 6. 종료");
			System.out.println("메뉴선택 > ");

		try {
			menu = Integer.parseInt(scan.nextLine());

			switch (menu) {

			case 1:
				insertWord(scan);
				System.out.println("단어등록>");
				String word = scan.nextLine();
				System.out.println("단어뜻>");
				String mean = scan.nextLine();

				map.put(word, mean);
				System.out.println("단어등록완료");
				break;

			case 2:
				searchWord(scan);
				System.out.println("검색단어>");
				String word1 = scan.nextLine();

				if (map.containsKey(word1)) {
					System.out.println(word1 + " : " + map.get(word1));
				} else {
					System.out.println("등록되지 않은 단어입니다");
				}
				break;
				
				case 3:
				modifyWord(scan);
				System.out.println("수정할 단어>");
				String word2 = scan.nextLine();

				if (map.containsKey(word2)) {
					System.out.println("변경할 뜻>");
					String mean2 = scan.nextLine();

					map.put(word2, mean2);

					System.out.println("단어수정완료");
				} else {
						System.out.println("등록되지 않은 단어입니다");
				}
				break;

			case 4:
				printWord(scan);
				if (map.isEmpty()) {
					System.out.println("등록된 단어가 없습니다");
				} else {
					System.out.println("---전체단어목록---");
					for (Map.Entry<String, String> print : map.entrySet()) {
						System.out.println(print.getKey() + " : " + print.getValue());
					}
				}
				break;

			case 5:
				removeWord(scan);
				System.out.println("삭제할 단어>");
				String word3 = scan.nextLine();

				if (map.containsKey(word3)) {
					map.remove(word3);

					System.out.println("단어삭제완료");
				} else {
					System.out.println("등록되지 않은 단어입니다.");
				}
				break;
			case 6:
				System.out.println("종료합니다.");
				break;

			default:
				System.out.println("잘못된 메뉴입니다");
				continue;
			}
		} catch (Exception e) {
			System.out.println("숫자를 다시 입력해주세요");
			}

		}
		scan.close();
	}

	private static void insertWord(Scanner scan) {
		// TODO Auto-generated method stub

	}

	private static void removeWord(Scanner scan) {
		// TODO Auto-generated method stub

	}

	private static void printWord(Scanner scan) {
		// TODO Auto-generated method stub

	}

	private static void modifyWord(Scanner scan) {
		// TODO Auto-generated method stub

	}

	private static void searchWord(Scanner scan) {
		// TODO Auto-generated method stub

	}

}
