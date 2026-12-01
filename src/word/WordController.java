package word;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilterWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class WordController {
	// 기본단어 추가
	// 1.단어등록|2.단어검색|3.단어수정|4.전체단어출력|5.단어삭제|6.종료
	// wordBook를 FileWriter, BufferedReader 해보기
	
//	public void saveWordBook() throws FileNotFoundException {
//		try {
//			FileWriter wb = new FileWriter("./src/word/readBook.txt");
//			BufferedReader br = new BufferedReader(new FileReader("readBook.txt"));
//	        for (Word w : wordBook) {
//
//	            wb.write(w.getWord() + "\n");
//
//	            wb.write(w.getMean().size() + "\n");
//
//	            for (String mean : w.getMean()) {
//	                wb.write(mean + "\n");
//	            }
//
//	            wb.close();
//	            System.out.println("파일 저장 완료!");
//	        }
//			
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
//		
//	}
	
	private List<Word> wordBook = new ArrayList<>();
	
	
	
	public WordController() {
		String word = "dog";
		List<String> mean = new ArrayList<>();
		mean.add("개");
		mean.add("개과 동물");
		mean.add("강아지");
		
		Word w = new Word(word, mean);
		
		String word2 = "cat";
		List<String> mean2 = new ArrayList<>();
		mean2.add("고양이");
		mean2.add("야옹이");
		mean2.add("호랑이과 동물");
		
		Word w2 = new Word(word2, mean2);
		
		wordBook.add(w);
		wordBook.add(w2);
		
		List<String> mean3 = new ArrayList<>(Arrays.asList("호랑이","어흥이"));
		wordBook.add(new Word("tiger", mean3));
		
	}

	public void insertWord(Scanner scan) {
		// String 단어 / List<String> 뜻1, 뜻2, 뜻3
		System.out.println("단어>");
		String word = scan.next();
		
		// 입력 받은 단어가 이미 있는 단어인지 확인
		if(wordBook.contains(new Word(word))) {
			System.out.println("이미 존재하는 단어 입니다.");
			return;
		}
		
		scan.nextLine(); // 이전에 입력된 enter 값을 지우기 (입력 버퍼 비우기)
		
		List<String> mean = new ArrayList<>();
		while(true) {
			System.out.println("뜻 > (종료:0)");
			// 뜻에 띄어쓰기 포함
			String m = scan.nextLine();
			if(m.equals("0")) {
				break;
			}
			mean.add(m);
		}
		wordBook.add(new Word(word, mean));
		System.out.println("단어 등록 완료!!");
	}

	public void searchWord(Scanner scan) {
		// 단어 검색
		System.out.println("단어 >");
		String word = scan.next();
		
		int index = wordBook.indexOf(new Word(word));
		// 검색어가 리스트에 없다면 -1 return
		if(index != -1) {
			wordBook.get(index).printMean();
			return;
		}
		System.out.println("검색 단어가 없습니다.");
		
	}

	public void modifyWord(Scanner scan) {
		// 단어 수정 
		/* 수정할 단어 입력 받기
		 * 해당 Word를 wordBook에서 검색 => index
		 * get(index) 단어 가져오기
		 * 뜻 리스트 보여주기 
		 * 몇번 뜻을 수정할지 숫자로 받기 => no-1 (mean 번지)
		 * 변경할 뜻 입력 받기
		 * getMean() => 뜻 가져오기 / setMean(no-1, 변경할 뜻)
		 * */
		System.out.println("단어 >");
		String word = scan.next();
		
		int index = wordBook.indexOf(new Word(word));
		if(index == -1) {
			System.out.println("없는 단어 입니다.");
			return;
		}
		wordBook.get(index).printMean(); // 뜻 출력
		
		System.out.println("변경할 의미 번호를 입력>");
		int no = scan.nextInt();
		if( no <= 0 || no > wordBook.get(index).getMean().size()) {
			System.out.println("없는 번지 입니다. 다시 시도");
			return;
		}
		System.out.println("변경 뜻 입력 >");
		scan.nextLine();
		String changeMean = scan.nextLine();
		wordBook.get(index).getMean().set(no-1, changeMean);
		
		System.out.println("수정 완료!!");
		
	}

	public void printWord() {
		// 전체 출력 - 정렬 해야함...
		
		wordBook.sort(null); // 이미 클래스에서 구현 완료
//		Collections.sort(wordBook); // 내부 구현에 따라 정렬
//		wordBook.sort(new Comparator<Word>(){
//
//			@Override
//			public int compare(Word o1, Word o2) {
//				// 단어만으로 정렬
//				return o1.getWord().compareTo(o2.getWord());
//			}
//			
//		});
		
		System.out.println("---단어장---");
		for(Word w : wordBook) {
			w.printMean();
		}
		
	}

	public void removeWord(Scanner scan) {
		// 단어 삭제
		// list remove(index) => 값을 리턴 / remove(Object) => boolean 리턴
		System.out.println("단어 >");
		String word = scan.next();
		
		boolean ok =  wordBook.remove(new Word(word));
		System.out.println(ok ? "삭제완료!!" : "없는 단어입니다.");
		
	}

	public void print(Scanner scan) {
		// 파일로 출력
		// StringBuffer 객체 사용 =. 추가 기능 append()
		// String 확장버전
		//StringBuffer => String 객체로 변환하여 저장
		
//	 	BufferedWriter bw = new BufferedWriter(new FileWriter("word.txt"));
		StringBuffer sb = new StringBuffer();
		sb.append("--단어장--");
		for(Word w : wordBook) {
			sb.append(w);
			sb.append("\n");
			
		}
//		bw.write(sb.toString());
		System.out.println("파일입력완료");
//		bw.close();
			
		}
	}
	
