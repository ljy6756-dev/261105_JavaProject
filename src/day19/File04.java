package day19;

import java.io.File;

public class File04 { 

	public static void main(String[] args) {
		// File 객체 : 경로+파일명+확장자+내용
		// D:\\AIweb_261102_ljy\\java_workspace
		// 파일 구분자 : 운영체제마다 /, \, \\ (윈도우, 맥, 리눅스, unix)
		// File.separator(분리) : 파일 구분자 자동 생성 메서드
		
		File file = new File("D:\\AIweb_261102_ljy\\java_workspace\\javaProject\\src\\word\\readBook.txt");
		
		File file2 = new File(file, file.separator + "\\javaProject\\test.txt");
		
		System.out.println(file2.getName()); // 파일명.확장자
		System.out.println(file2.getParent()); // 경로
		System.out.println(file2.getPath());  // 경로 + 파일명.확장자

		file2.exists(); // 파일의 존재 여부를 확인 T/F
		
	}

}
